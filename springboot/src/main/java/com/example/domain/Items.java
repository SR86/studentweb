package com.example.domain;
/**
 * springboot
 * com.example.domain
 * 86138
 * 2023 12 28
 * 22 02
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 22:02
 **/
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.persistence.*;
@Table(name="experimentitems")
@Entity
@CrossOrigin(originPatterns = "*",allowedHeaders = "*",methods = {},allowCredentials = "true")
public class Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String itemno;
    private String itemname;
    private String courseno;
    private  long itemhour;
    private String itemcontent;
    private long itemtype;
    private long iscompulsory;

    public String getItemno() {
        return itemno;
    }

    public void setItemno(String itemno) {
        this.itemno = itemno;
    }

    public String getItemname() {
        return itemname;
    }

    public void setItemname(String itemname) {
        this.itemname = itemname;
    }

    public String getCourseno() {
        return courseno;
    }

    public void setCourseno(String courseno) {
        this.courseno = courseno;
    }

    public long getItemhour() {
        return itemhour;
    }

    public void setItemhour(int itemhour) {
        this.itemhour = itemhour;
    }

    public String getItemcontent() {
        return itemcontent;
    }

    public void setItemcontent(String itemcontent) {
        this.itemcontent = itemcontent;
    }

    public long getItemtype() {
        return itemtype;
    }

    public void setItemtype(int itemtype) {
        this.itemtype = itemtype;
    }

    public long getIscompulsory() {
        return iscompulsory;
    }

    public void setIscompulsory(int iscompulsory) {
        this.iscompulsory = iscompulsory;
    }

    public Items(){

    }

}
