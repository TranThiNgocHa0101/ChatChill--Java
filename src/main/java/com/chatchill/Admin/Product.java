package com.chatchill.Admin;

import javafx.scene.image.Image;

import java.util.Date;

public class Product {
    private Integer id;
    private String musicid;
    private  String musicname;
    private  String musicartist;
    private String musiccomposed;
    private  String musicproducter;
    private  String image;
    private  Date date;

private  String linkmusic;
    private String color;
    public String getColor() {
        return color;
    }



    public Product(Integer id , String musicid, String musicname, String musicartist, String musiccomposed, String musicproducter,
                   String linkmusic,
                   String image, Date date ){
        this.id = id;
        this.musicid=musicid;
        this.musicname=musicname;
        this.musicartist =musicartist;
        this.musiccomposed=musiccomposed;
        this.musicproducter=musicproducter;
        this.linkmusic=linkmusic;
        this.image =image;
        this.date=date;

    }

    public Integer getId() {
        return id;
    }

    public String getMusicid() {
        return musicid;
    }

    public String getMusicname() {
        return musicname;
    }

    public String getMusicartist() {
        return musicartist;
    }

    public String getMusiccomposed() {
        return musiccomposed;
    }

    public String getMusicproducter() {
        return musicproducter;
    }

    public String getLinkmusic() {
        return linkmusic;
    }

    public String getImage() {
        return image;
    }

    public Date getDate() {
        return date;
    }


}

