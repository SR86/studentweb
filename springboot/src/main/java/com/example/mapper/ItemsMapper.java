package com.example.mapper;
/**
 * springboot
 * com.example.mapper
 * 86138
 * 2023 12 28
 * 22 04
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 22:04
 **/
import com.example.domain.Courses;
import com.example.domain.Items;
import org.apache.ibatis.annotations.*;
import java.util.List;
@Mapper

public interface ItemsMapper {
//    查询全部

    @Select("select * from experimentitems")
    List<Items> findAlli();

//    新增数据

    @Insert("insert into experimentitems (itemno,itemname,courseno,itemhour,itemcontent,itemtype,iscompulsory) values (${itemno},#{itemname},#{courseno},#{itemhour},#{itemcontent},#{itemtype},#{iscompulsory})")
    public void savei(Items item);

//    删除数据

    @Delete("delete from experimentitems where itemno=#{itemno}")
    public void deletei(String itemno);

        @Select("select * from experimentitems where itemname like " + "'%${itemname}%'")
        List<Items> selecti(String itemname);

//    更新数据

    @Update("update experimentitems "+
            "set itemname=#{itemname},"+
            "courseno=#{courseno},itemhour=#{itemhour},"+
            "itemcontent=#{itemcontent},"+
            "itemtype=#{itemtype},iscompulsory=#{iscompulsory}"+
            " where itemno=#{itemno}")
    public void updatei(Items item);

}
