package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="product_table")
public class Product
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;
    private double price;
    private int quantity;

    public Product(){}

    public Product(String name,String description,Date date,String status,double price,int quantity)
    {
        this.name=name;
        this.description=description;
        this.date=date;
        this.status=status;
        this.price=price;
        this.quantity=quantity;
    }

    public int getId(){return id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
}