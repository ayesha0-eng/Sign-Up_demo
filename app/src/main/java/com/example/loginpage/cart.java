package com.example.loginpage;

public class cart {
    private int image;
    private String name;
    private double price;
    private double weight;
    private int num;
    String heartKey;

    private boolean showDelete = false;


    public cart(int image, String name, double price, double weight, int num,String heartKey) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.num = num;
        this.heartKey=heartKey;

    }


    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getWeight() {
        return weight;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getHeartKey() {
        return heartKey;
    }

    public void setHeartKey(String heartKey) {
        this.heartKey = heartKey;
    }

    public boolean isShowDelete() {
        return showDelete;
    }

    public void setShowDelete(boolean showDelete) {
        this.showDelete = showDelete;
    }



    }


