package com.example.mapper;

import com.example.domain.Courses;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CoursesMapper{
    //查询全部
   @Select("select * from courses")
   List<Courses> findAllc();
//    新增数据

    @Insert("insert into courses (courseno,coursename,credit,credithour,coursetype,"+
            "experimenttype,description) values"+
            " (#{courseno},#{coursename},#{credit},"+
            "#{credithour},#{coursetype},#{experimenttype},#{description})")
    void savec(Courses courses);

//    删除数据

    @Delete("delete from courses where courseno=#{courseno}")
    void  deletec(String courseno);

//    根据courseno查找
        @Select("select * from courses where coursename like " + "'%${coursename}%'")
        List<Courses> selectc(String coursename);


//    更新数

    @Update("update courses set coursename=#{coursename},"+
            "credit=#{credit},credithour=#{credithour},"+
            "coursetype=#{coursetype},experimenttype=#{experimenttype},"+
            "description=#{description} where courseno=#{courseno}")
    void  updatec(Courses course);

}