package com.nextgen.commodityanalyser.ModelClass;

public class UserProductModelClass {

    String id;
    String name;
    String image;
    String price;
    String quantity;

    public UserProductModelClass(String id,String name,String image,String price,String quantity) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }


    public String getImage(){
        return image;
    }

    public String getPrice(){
        return price;
    }
    public String getQuantity(){
        return quantity;
    }
}
