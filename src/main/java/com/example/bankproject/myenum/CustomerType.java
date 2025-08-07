package com.example.bankproject.myenum;

public enum CustomerType {
    CUSTOMER,
    ACCOUNTANT;
    public String toString(){
        switch(this){
            case CUSTOMER:return "CUSTOMER";
            case ACCOUNTANT:return "ACCOUNTANT";
            default:return super.toString();
        }
    }
}
