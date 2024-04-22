package com.nextgen.commodityanalyser.ModelClass;

public class MessageModelClass {

    String id;
    String uid;
    String rid;
    String message;

    public MessageModelClass(String id,String uid,String rid,String message) {
        this.id = id;
        this.uid = uid;
        this.rid = rid;
        this.message = message;
    }

    public String getId(){
        return id;
    }

    public String getUid(){
        return uid;
    }

    public String getRid(){
        return rid;
    }

    public String getMessage(){
        return message;
    }


}
