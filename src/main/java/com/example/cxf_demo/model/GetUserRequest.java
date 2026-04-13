package com.example.cxf_demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetUserRequest", propOrder = { "id", "name" })
@XmlRootElement(name = "GetUserRequest")
public class GetUserRequest {
    protected String id;
    protected String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
