package com.example.domain;
/**
 * springboot
 * com.example.domain
 * 86138
 * 2023 12 29
 * 12 57
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/29 12:57
 **/
import org.springframework.transaction.annotation.Transactional;
//import sun.security.x509.URIName;

import javax.persistence.*;
@Transactional
@Table(name = "user")
@Entity
//声明实体类
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long uid;
    private String uname;
    private String password;
    private  String role;
    public  User(String name,String passwd,String role){
        this.uname=name;
        this.password=passwd;
        this.role=role;
    };
    public long getUid() {
        return uid;
    }

    public void setUid(long uid) {
        this.uid = uid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    @Override
    public String toString(){
        return "User{"+
                "id="+uid+
                ",username='"+uname+'\''+
                ",password='"+password+'\''+
                ",role='"+role+'\''+
                '}';
    }
}
