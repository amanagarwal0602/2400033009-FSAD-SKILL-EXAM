package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name="restaurant")

public class Restaurant
{

@Id
private int id;

private String name;

private Date date;

private String status;

public Restaurant()
{
}

public int getId()
{
return id;
}

public void setId(int id)
{
this.id=id;
}

public String getName()
{
return name;
}

public void setName(String name)
{
this.name=name;
}

public Date getDate()
{
return date;
}

public void setDate(Date date)
{
this.date=date;
}

public String getStatus()
{
return status;
}

public void setStatus(String status)
{
this.status=status;
}

}