package com.tedu.vehicle.pojo.request.baseRequest;

import com.github.pagehelper.PageHelper;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PageRequestDTO {
    private Integer page;
    private Integer pageSize;

    public PageRequestDTO(Integer page, Integer pageSize) {
        if (page == null || page <= 0) {
            this.page = 1;
        } else {
            this.page = page;
        }
        if (pageSize == null || pageSize <= 0) {
            this.pageSize = 10;
        } else {
            this.pageSize = pageSize;
        }
        PageHelper.startPage(this.page, this.pageSize);
    }
}
