package com.ty;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="company")
public class company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String name;
    private  int noBranch;
    private  int noEmployee;
    private String location;
    private  long phno;
    @OneToOne
    private gst gs;
    
    public company(int id, String name, int noBranch, int noEmployee, String location, long phno) {
        super();
        this.id = id;
        this.name = name;
        this.noBranch = noBranch;
        this.noEmployee = noEmployee;
        this.location = location;
        this.phno = phno;
    
    }
    public gst getgst() {
        return gs;
    }
    public void setgst(gst gs) {
        this.gs = gs;
    }
    public company() {
        super();
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getNoBranch() {
        return noBranch;
    }
    public void setNoBranch(int noBranch) {
        this.noBranch = noBranch;
    }
    public int getNoEmployee() {
        return noEmployee;
    }
    public void setNoEmployee(int noEmployee) {
        this.noEmployee = noEmployee;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public long getPhno() {
        return phno;
    }
    public void setPhno(long phno) {
        this.phno = phno;
    }
    
}