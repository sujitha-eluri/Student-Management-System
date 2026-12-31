package com.example.advanced;
import jakarta.persistence.*;
@Entity
public class Address {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String street, city, state, postalCode;
 public Address(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getStreet(){return street;} public void setStreet(String v){street=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getState(){return state;} public void setState(String v){state=v;}
 public String getPostalCode(){return postalCode;} public void setPostalCode(String v){postalCode=v;}
}
