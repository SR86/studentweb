package com.example.service;

import com.example.domain.Items;
import java.util.List;
/**
 * springboot
 * com.example.service
 * 86138
 * 2023 12 28
 * 22 06
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 22:06
 **/
public interface ItemsService {

    //    查询全部
    List<Items> findAlli();

//    新增数据

    void savei(Items items);

//    删除数据

    void  deletei(String itemno);

//    根据itemno查找

    List<Items> selecti(String itemname);

//    更新

    void updatei (Items items);


}
