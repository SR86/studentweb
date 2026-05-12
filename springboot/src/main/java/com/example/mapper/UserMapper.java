package com.example.mapper;

/**
 * springboot
 * com.example.mapper
 * 86138
 * 2023 12 29
 * 12 59
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/29 12:59
 **/

import com.example.domain.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;

import javax.transaction.Transactional;
import java.util.List;
/**
 * sptest
 * com.southwind.sptest.repository
 * 86138
 * 2023 11 28
 * 16 40
 *
 * @author zmx
 * description :不可描述
 * @date 2023/11/28 16:40
 **/

@Transactional
@Mapper
public interface UserMapper {
    // 查询全部
    @Transactional
    @Select("select * from user")
    List<User> findAll();

    // 插入用户并返回插入的用户对象
    @Transactional
    @Insert("insert into user (uname,password,role) values(#{uname},#{password},#{role})")
    @Options(useGeneratedKeys = true, keyProperty = "uid")//后添得register
    public User save(User user);

    // 通过用户名查找用户 and role
    @Transactional
    @Select("select * from user where uname=#{uname}")
    User findByUname(String uname);

    // 通过用户名和密码和role查找用户
    @Transactional
    @Select("SELECT * FROM user WHERE uname = #{uname} AND password=#{password}")
    User findByUnameAndPassword(String uname,String password,String role);

}