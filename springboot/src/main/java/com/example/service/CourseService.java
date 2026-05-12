package com.example.service;

import com.example.domain.Courses;

import java.util.List;

public interface CourseService {

    //    查询全部

    List<Courses> findAllc();

//    新增数据

    void savec(Courses courses);

//    删除数据

    void deletec(String courseno);

//    根据no查找

    List<Courses> selectc(String coursename);

    void updatec (Courses course);
}