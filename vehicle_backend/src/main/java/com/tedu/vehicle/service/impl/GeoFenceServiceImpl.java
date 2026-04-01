package com.tedu.vehicle.service.impl;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.GeoFenceCarMapper;
import com.tedu.vehicle.dao.GeoFenceMapper;
import com.tedu.vehicle.dao.VehicleBaseInfoMapper;
import com.tedu.vehicle.enums.GeoFenceStatusEnum;
import com.tedu.vehicle.pojo.model.*;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceCarQueryDto;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceQueryDto;
import com.tedu.vehicle.pojo.request.requestDto.GeoCarInfoDTO;
import com.tedu.vehicle.pojo.request.requestDto.GeoInsetDTO;
import com.tedu.vehicle.pojo.vo.AllocationGeoVo;
import com.tedu.vehicle.pojo.vo.GeoFenceVO;
import com.tedu.vehicle.service.GeoFenceService;
import com.tedu.vehicle.utils.TrackDetailControlUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
@Service
public class GeoFenceServiceImpl implements GeoFenceService {
    @Resource
    private GeoFenceMapper geoFenceMapper;
    @Resource
    private GeoFenceCarMapper geoFenceCarMapper;
    @Resource
    private VehicleBaseInfoMapper vehicleBaseInfoMapper;

    private  static  String ENTITYURL="https://yingyan.baidu.com/api/v3/fence/addmonitoredperson";//新增围栏监控对象
    private  static  String ADDENTITY="https://yingyan.baidu.com/api/v3/entity/add";//新增围栏车辆

    private  static  String GEOURL="https://yingyan.baidu.com/api/v3/fence/createcirclefence";//圆形围栏
    private  static  String POLYGON="https://yingyan.baidu.com/api/v3/fence/createpolygonfence";//方形围栏
    private  static  String DELETEMONITO="https://yingyan.baidu.com/api/v3/fence/delete";//删除监控对象
    private  static  String AK="Xa9GH0shhflaYIr6XUS0iqDE39SpSlx8";

    //地理围栏分页查询
    @Override
    public PaginationResult<GeoFenceVO> list(Integer page, Integer pageSize, GeoFenceQueryDto geoFenceQueryDto) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<GeoFence> list = geoFenceMapper.pageQuery(geoFenceQueryDto);
        list.forEach(GeoFence->{
            List<GeoFenceCar> geoFenceCarList= geoFenceCarMapper.carInfoListSelect(GeoFence.getId());
            GeoFence.setGeoFenceCarList(geoFenceCarList);
        });
        PageInfo<GeoFence> pageInfo = new PageInfo<>(list);

        List<GeoFenceVO> geoFenceVOList = pageInfo.getList().stream().map(geoFence -> {
            GeoFenceVO GeoFenceVO = new GeoFenceVO();
            BeanUtils.copyProperties(geoFence, GeoFenceVO);
            return GeoFenceVO;
        }).collect(Collectors.toList());
        return new PaginationResult<>(pageInfo.getTotal(), geoFenceVOList);
    }

    //提供给其页面的分页查询车辆信息
    @Override
    public PaginationResult<AllocationGeoVo> allocationGeoQuery(Integer page, Integer pageSize, GeoFenceQueryDto geoFenceQueryDto) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<GeoFence> list = geoFenceMapper.pageQuery(geoFenceQueryDto);
        List<AllocationGeo> parmslist=new ArrayList<>();
        list.forEach(GeoFence->{
            AllocationGeo allocationGeo=new AllocationGeo();
            BeanUtils.copyProperties(GeoFence, allocationGeo);
            //根据围栏id查询所有的车辆id
            List<String> idList= geoFenceCarMapper.carIDList(GeoFence.getId());
            //根据车辆id查出所有待分配车辆信息
            List<VehicleBaseInfo> vehicleList= vehicleBaseInfoMapper.selectByPrimaryKeyUseGeo(idList);
            allocationGeo.setVehicletype("城市客车,大货车,小货车");
            allocationGeo.setAwaitNum(vehicleList.size());//可用车辆
            allocationGeo.setBindCarNum(idList.size());//绑定车辆
            allocationGeo.setVehicleList(vehicleList);//车辆信息
            parmslist.add(allocationGeo);
        });
        PageInfo<AllocationGeo> pageInfo = new PageInfo<>(parmslist);

        List<AllocationGeoVo> geoAllocationGeoVoList = pageInfo.getList().stream().map(allocationGeo -> {
            AllocationGeoVo allocationGeoVo = new AllocationGeoVo();
            BeanUtils.copyProperties(allocationGeo, allocationGeoVo);
            return allocationGeoVo;
        }).collect(Collectors.toList());
        return new PaginationResult<>(pageInfo.getTotal(), geoAllocationGeoVoList);
    }

    //新增围栏信息
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void insert(GeoInsetDTO geoInsetDTO) throws Exception {
        //判断是否圆形还是矩形
        String type = geoInsetDTO.getGeoFenceType();
        //getuid
        String uuid = UUID.randomUUID().toString();
        // 构造请求参数
        Map<String, Object> params = new HashMap<>();
        //鹰眼识别的加密标识码
        params.put("ak", AK);
        if (GeoFenceStatusEnum.RECTANGLE.getCode().equals(type)) {
            //创建圆形围栏
            params.put("service_id", "237073");
            params.put("fence_name", geoInsetDTO.getGeoFenceName());    // 围栏名称
            params.put("monitored_person", ""); // 监控对象
            params.put("longitude", String.valueOf(geoInsetDTO.getLongitude()));// 围栏圆心经度
            params.put("latitude", geoInsetDTO.getLatitude());  // 围栏圆心纬度
            params.put("radius", geoInsetDTO.getRadius());//围栏半径
            params.put("coord_type", "bd09ll");//坐标类型 固定类型
            params.put("url", GEOURL);
        } else if (GeoFenceStatusEnum.ROUND.getCode().equals(type)) {
            //创建矩形围栏
            params.put("service_id", "237073");
            params.put("fence_name", geoInsetDTO.getGeoFenceName());    // 围栏名称
            params.put("monitored_person", ""); // 监控对象
            params.put("vertexes", geoInsetDTO.getVertexes());       // 多边形围栏形状点
            params.put("coord_type", "bd09ll");//多边形围栏形状点
            params.put("denoise", "");
            params.put("sn", "");
            params.put("url", POLYGON);
        }
        // 发送Post请求
        String json = TrackDetailControlUtil.sendPost(params);
        Map<String, Object> map = JSON.parseObject(json);
        String status = map.get("status").toString();
        String fence_id="";
        if (status.equals("0")) {
            fence_id=map.get("fence_id").toString();//鹰眼围栏id
        }
            //将提交的信息保存到表
            GeoInsert geoInsert = new GeoInsert();
            BeanUtils.copyProperties(geoInsetDTO, geoInsert);
            geoInsert.setId(uuid);
            geoInsert.setGeoFenceLength("10km");//围栏长度
            geoInsert.setGeoFenceState(GeoFenceStatusEnum.OPEEN.getCode().toString());//围栏状态
            geoInsert.setCreateTime(new Date());//创建时间
            geoInsert.setCompanyID("");//企业编号
            geoInsert.setFence_id(fence_id);
            geoInsert.setCreatePerson("");//创建人
            geoFenceMapper.insertGeo(geoInsert);
    }

    @Override
    public void updateGeoStats(String id,String geoFenceState) throws Exception {
        //更新围栏信息
        geoFenceMapper.updateGeoFenceState(id ,geoFenceState);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertCar(GeoCarInfoDTO geoCarInfoDTO) throws Exception {
        //获取围栏ID
        List<Map<String,String>> lists=geoCarInfoDTO.getGeoFenceCars();
        for (Map map : lists) {
            //创建服务对象
            map.put("id",geoCarInfoDTO.getUid());
            map.put("fence_id",geoCarInfoDTO.getFence_id());
            map.put("vehicletype",map.get("cartype"));
            Map<String, Object> paramsAdds = new HashMap<>();
            paramsAdds.put("ak", AK);
            paramsAdds.put("service_id", "237073"  );//服务id
            paramsAdds.put("fence_id",geoCarInfoDTO.getFence_id());//围栏id
            String entity_name=map.get("vehiclebrand").toString()+"_"+map.get("licenseplate").toString();
            paramsAdds.put("entity_name",entity_name );//车辆类型
            paramsAdds.put("url",ADDENTITY);
            //新增服务端的实体
             String res=TrackDetailControlUtil.sendPost(paramsAdds);
            //测试上传轨迹
            TrackDetailControlUtil.dealTrackData(AK,"237073",entity_name);
            //更新车辆状态
            VehicleBaseInfo vehicle=new VehicleBaseInfo();
            vehicle.setId(Integer.valueOf(map.get("license_id").toString()));
            vehicle.setGeocarStatus(GeoFenceStatusEnum.BOUND.getCode());//已绑定
            vehicle.setUpdateTime(new Date());
            vehicleBaseInfoMapper.updateByCarId(vehicle);
            map.put("id",geoCarInfoDTO.getUid());
       }
            //存入数据
          geoFenceCarMapper.insertGeoCar(lists);
    }

    @Override
    public void update(GeoInsetDTO geoInsetDTO) throws Exception {
        //更新围栏信息
        geoFenceMapper.updateGeoFence(geoInsetDTO);

    }

    //根据id删除地理围栏的信息
    @Override
    public void delete(String id) throws Exception {
        // 构造请求参数
        Map<String, Object> params = new HashMap<>();
        params.put("ak", AK);
        params.put("service_id", "237073");
        params.put("fence_id", id);
        params.put("url","https://yingyan.baidu.com/api/v3/fence/delete");
        //删除地理围栏
        TrackDetailControlUtil.sendPost(params);
        List<String> carIds= geoFenceCarMapper.carIDList(id);
          if(carIds.size()>0 ){
              //更新车辆信息表
              vehicleBaseInfoMapper.updateByCarIds(carIds);
          }
          geoFenceMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteVehicle(String licenseid) {
        //更新车辆状态
        VehicleBaseInfo vehicle=new VehicleBaseInfo();
        vehicle.setId(Integer.valueOf(licenseid));
        vehicle.setGeocarStatus(GeoFenceStatusEnum.UNBOUND.getCode().toString());//未绑定
        //更新车辆信息表
        vehicleBaseInfoMapper.updateByCarId(vehicle);
        geoFenceCarMapper.deleteVehicleInfo(licenseid);
    }



    @Override
    public PaginationResult<GeoFenceCar> geoCarQuery(Integer page,Integer pageSize,GeoFenceCarQueryDto geoFenceCarQueryDto) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<GeoFenceCar> list = geoFenceCarMapper.geoCarQuery(geoFenceCarQueryDto);
        PageInfo<GeoFenceCar> pageInfo = new PageInfo<>(list);

        return new PaginationResult<>(pageInfo.getTotal(), list);
    }

    @Override
    public Object queryEntityByEagleEye(String entity) throws Exception {
        // 构造请求参数
        Map<String, Object> params = new HashMap<>();
        params.put("ak", AK);
        params.put("service_id", "237073");
        params.put("entity", entity);
        params.put("filter", "null");
        params.put("url","https://yingyan.baidu.com/api/v3/entity/search");
        //调用请求接口
        ResponseEntity<String> res= TrackDetailControlUtil.sendGet(params);
        return JSONArray.parse(res.getBody());
    }


}
