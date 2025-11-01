package com.example.recyclerview.Model;

public class Radio {
    private String name, tacgia;
    private int img1, img2, img3;

    public Radio(String name, String tacgia, int img1, int img2, int img3) {
        this.name = name;
        this.tacgia = tacgia;
        this.img1 = img1;
        this.img2 = img2;
        this.img3 = img3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTacgia() {
        return tacgia;
    }

    public void setTacgia(String tacgia) {
        this.tacgia = tacgia;
    }

    public int getImg1() {
        return img1;
    }

    public void setImg1(int img1) {
        this.img1 = img1;
    }

    public int getImg2() {
        return img2;
    }

    public void setImg2(int img2) {
        this.img2 = img2;
    }

    public int getImg3() {
        return img3;
    }

    public void setImg3(int img3) {
        this.img3 = img3;
    }
}
