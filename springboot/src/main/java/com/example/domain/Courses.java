package com.example.domain;

import javax.persistence.*;
/**
 * springboot
 * com.example.domain
 * 86138
 * 2023 12 28
 * 17 21
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 17:21
 **/
//Courses 实体类
@Table(name="courses")
@Entity
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String courseno;
    private  String coursename;
    private long credit;
    private  long credithour;
    private long coursetype;
    private long experimenttype;
    private String description;


    public String getCourseno() {
        return courseno;
    }

    public void setCourseno(String courseno) {
        this.courseno = courseno;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public long getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public long getCredithour() {
        return credithour;
    }

    public void setCredithour(int credithour) {
        this.credithour = credithour;
    }

    public long getCoursetype() {
        return coursetype;
    }

    public void setCoursetype(int coursetype) {
        this.coursetype = coursetype;
    }

    public long getExperimenttype() {
        return experimenttype;
    }

    public void setExperimenttype(int experimenttype) {
        this.experimenttype = experimenttype;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Courses(){

    }

}
