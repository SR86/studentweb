//package com.example.service.servicelmpl;
package com.example.service.serviceImpl;
import com.example.domain.Courses;
import com.example.mapper.CoursesMapper;
import com.example.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired(required = false)
    public CoursesMapper coursesmapper;


    @Override
    public List<Courses> findAllc() {
        return coursesmapper.findAllc();
    }

    @Override
    public  void savec(Courses course) {
        coursesmapper.savec(course);
    }


    @Override
    public void deletec(String courseno) {
        coursesmapper.deletec(courseno);
    }

    @Override
    public List<Courses> selectc(String coursename) {

        return coursesmapper.selectc(coursename);
    }


    @Override
    public void updatec(Courses course) {
        coursesmapper.updatec(course);
    }
}