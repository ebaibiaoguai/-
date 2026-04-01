package com.tedu.vehicle.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

public class TrackDetailControlUtil {

    private  static  String ENTITYURL="https://yingyan.baidu.com/api/v3/track/addpoints";//上传单个轨迹点


       //重定向跳转百度鹰眼服务端
      protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
          String redirectURL = "https://lbsyun.baidu.com/trace/admin/service";
          resp.sendRedirect(redirectURL);
      }

    //服务端轨迹上传--目前只支持手动测试数据
    public static void dealTrackData(String AK, String service_id, String entity_name ) throws Exception {
        // 北京市的经度范围
        double minLongitude = 116.3000;
        double maxLongitude = 116.4914;
        // 北京市的纬度范围
        double minLatitude = 39.8271;
        double maxLatitude = 40.0265;;
        //速度
        double minSpeed = 20.1;
        double maxSpeed = 60.1;
        Random random = new Random();

        // 获取当前日期和时间
        Calendar calendar = Calendar.getInstance();
        long currentMillis  = calendar.getTimeInMillis();
        // 构造请求参数
        Map<String, Object> params = new HashMap<>();
        List<Map<String,Object>> parmList=new ArrayList<>();
        params.put("ak",AK);
        params.put("service_id",service_id);
        params.put("url",ENTITYURL);
        double lonIncrement = (maxLongitude - minLongitude) / 5;
        double latIncrement = (maxLatitude - minLatitude) / 5;
        for (int i = 0; i < 10; i++) {
            double randomLongitude = minLongitude + i * lonIncrement;
            double randomLatitude = minLatitude + i * latIncrement;
            double randomSpeed1=minSpeed+(maxSpeed-minSpeed)* random.nextDouble();//随机速度
//            double randomLongitude = Math.round(randomLongitude1 * 100.0) / 100.0;
//            double randomLatitude = Math.round(randomLatitude1 * 100.0) / 100.0;
            double randomSpeed = Math.round(randomSpeed1 * 100.0) / 100.0;
            long randomMillis = currentMillis - (i * 60 * 1000); // 一分钟是60秒，转换为毫秒
            long randomUnixTimestamp = randomMillis / 1000L; // 转换为秒
            System.out.println("坐标点 " + (i + 1) + ": 经度 " + randomLongitude + ", 纬度 " + randomLatitude+"速度"+randomSpeed+"时间"+randomUnixTimestamp);
            Map<String,Object> param=new HashMap<>();
            param.put("entity_name",entity_name);
            param.put("latitude",randomLatitude);
            param.put("longitude",randomLongitude);
            param.put("loc_time",randomUnixTimestamp);
            param.put("coord_type_input","wgs84");
            param.put("speed",randomSpeed);
            param.put("direction","173");
            param.put("height","22");
            parmList.add(param);
        }
        String pointlist= JSON.toJSONString(parmList, SerializerFeature.DisableCircularReferenceDetect);
        params.put("point_list",pointlist);
        sendPost(params);
    }
    //服务端轨迹纠偏处理
  //  public static void


    /**
     * 调用外部接口的方法
     * @param params
     * @return
     * @throws Exception
     */
    public static String sendPost(Map<String, Object> params) throws Exception {
        String url=String.valueOf(params.get("url"));
        // 构造请求URL
        StringBuilder sb = new StringBuilder(url);
        if (params != null && !params.isEmpty()) {
            sb.append("?");
            for (String key : params.keySet()) {
                sb.append(key).append("=").append(params.get(key)).append("&");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        String reqUrl = sb.toString();
        System.out.println(reqUrl);

        StringBuilder postData = new StringBuilder();
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                postData.append(key).append("=").append(params.get(key)).append("&");
            }
            postData.deleteCharAt(postData.length() - 1);
        }
        byte[] postDataBytes = postData.toString().getBytes("UTF-8");

        URL postUrl = new URL(reqUrl);
        HttpURLConnection conn = (HttpURLConnection) postUrl.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setUseCaches(false);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
        conn.getOutputStream().write(postDataBytes);
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder result = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            result.append(line);
        }
        br.close();
        conn.disconnect();
        return result.toString();
    }


     public static ResponseEntity<String> sendGet(Map<String, Object> params) throws Exception {
         RestTemplate restTemplate = new RestTemplate();

         // 设置请求头
         HttpHeaders headers = new HttpHeaders();
         headers.add("Content-Type", "application/json");

         // 构建请求URL
         UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(String.valueOf(params.get("url")))
                 .queryParam("ak", params.get("ak"))
                 .queryParam("service_id", params.get("service_id"))
                 .queryParam("entity_name", params.get("entity"))
                 .queryParam("filter", "")  ;


         // 发送GET请求
         ResponseEntity<String> response = restTemplate.exchange(
                 builder.toUriString(),
                 HttpMethod.GET,
                 null,
                 String.class
         );

         return response;

     }

}
