package com.example.bankproject.myenum;

public enum AccountType {
    SAVING,
    JOINT,
    CONCURRENT,
    ACTIVE,
    INACTIVE;
    public String toString(){
        switch(this){
            case SAVING:return "SAVING";
            case JOINT:return "JOINT";
            case CONCURRENT:return"CONCURRENT";
            case ACTIVE:return"ACTIVE";
            case INACTIVE:return"INACTIVE";
            default:return super.toString();
        }
    }
}
