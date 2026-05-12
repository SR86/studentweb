package com.example.controller;
import com.example.common.Result;
import com.example.domain.Courses;
import com.example.domain.User;
import com.example.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RestController
public class CoursesController {
    @Autowired(required = false)


    private CourseService courseservice;
    @GetMapping("/course")
//    @RequestBody Map<String , List> result
    public Result courseList(){
        List<Courses> courses=courseservice.findAllc();
        return Result.success(courses);
    }

    //    新增数据
    @PostMapping("/course/add")
    public Result save(@RequestBody Courses course){

        courseservice.savec(course);
        return Result.success();
    }

    @DeleteMapping("/course/delete/{courseno}")
    public Result delete(@PathVariable String courseno){
        System.out.println("delete方法执行");
        courseservice.deletec(courseno);
        return Result.success();
    }

    //根据courseno进行查找
    @GetMapping("/course/select/{coursename}")
        public Result select(@PathVariable String coursename){
        System.out.println("查找");
        List<Courses> courses=  courseservice.selectc(coursename);
        System.out.println("Test"+Result.success(courses));
        return Result.success(courses);
    }

    //  更新
    @PutMapping("/course/update")
    public Result updateCourse(@RequestBody Courses course){
        courseservice.updatec(course);
        System.out.println(course);
        return Result.success();

    }
}
