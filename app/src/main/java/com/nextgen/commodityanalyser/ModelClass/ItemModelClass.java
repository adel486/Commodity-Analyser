package com.nextgen.commodityanalyser.ModelClass;

public class ItemModelClass {

    String id;
    String name;
    String image;
    String price;
    String quantity;
    String sellerId;
    String supplier_name;

    public ItemModelClass(String id,String name,String image,String price,String quantity,String sellerId,String supplier_name) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.price = price;
        this.quantity = quantity;
        this.sellerId = sellerId;
        this.supplier_name = supplier_name;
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

    public String getSellerId(){
        return sellerId;
    }

    public String getSupplier_name(){
        return supplier_name;
    }


}
