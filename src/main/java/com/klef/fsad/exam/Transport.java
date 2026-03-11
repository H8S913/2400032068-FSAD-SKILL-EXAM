package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Transport
{
    @Id
    public int id;

    public String name;
    public String date;
    public String status;
    public String type;
}
