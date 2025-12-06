package com.ty;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class gst {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String gstno;
    private String state;
    private String country;
    public gst(int id, String gstno, String state, String country) {
        super();
        this.id = id;
        this.gstno = gstno;
        this.state = state;
        this.country = country;
    }
    public gst() {
        super();
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getGstno() {
        return gstno;
    }
    public void setGstno(String gstno) {
        this.gstno = gstno;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    }