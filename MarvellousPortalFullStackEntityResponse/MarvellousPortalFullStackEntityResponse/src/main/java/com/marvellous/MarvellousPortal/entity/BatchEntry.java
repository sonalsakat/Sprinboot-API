package com.marvellous.MarvellousPortal.entity;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;

import java.lang.annotation.Documented;

@Documented(collection ="batch_entry")
public class BatchEntry
{
    private int id;
    private String Name;
    private int fees;

    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getId()
    {
        return id;
    }

    public void setId(long id) {
        this.id = (int) id;
    }



}
