package com.hackerrank.sample.dto;

public class ProdInfo {

       private Integer price;
       private String barcode;
       
       public ProdInfo (Integer a, String b){
            price=a;
            barcode=b;
       }

      public Integer getPrice(){
          return price;
      }

      public String getBarCode(){
          return barcode;
      }

      public  void setBarCode(String a){
          barcode=a;
      }

      public void setPrice(Integer b){
          price=b;
      }



}