package com.nextgen.commodityanalyser.ModelClass;

public class ChatModelClass {

    String id;
    String sid;
    String name;
    String rid;
    String message;

    public ChatModelClass(String id,String sid,String name,String rid,String message) {
        this.id = id;
        this.sid = sid;
        this.name = name;
        this.rid = rid;
        this.message = message;
    }

    public String getId(){
        return id;
    }

    public String getSid(){
        return sid;
    }

    public String getName(){
        return name;
    }

    public String getRid(){
        return rid;
    }

    public String getMessage(){
        return message;
    }
}
