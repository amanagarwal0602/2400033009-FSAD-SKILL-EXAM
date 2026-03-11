package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();

  // INSERT
  Session session = sf.openSession();
  Transaction tx = session.beginTransaction();

  Restaurant r = new Restaurant();

  r.setId(1);
  r.setName("hello");
  r.setDate(new Date());
  r.setStatus("closed");

  session.save(r);

  tx.commit();
  session.close();


  // UPDATE USING session.update()
  session = sf.openSession();
  tx = session.beginTransaction();

  Restaurant r1 = session.get(Restaurant.class,1);

  r1.setName("hello");
  r1.setStatus("closed");

  session.update(r1);

  tx.commit();
  session.close();


  // UPDATE USING HQL
  session = sf.openSession();
  tx = session.beginTransaction();

  Query q = session.createQuery(
  "update Restaurant set name=:name,status=:status where id=:id"
  );

  q.setParameter("name","world");
  q.setParameter("status","active");
  q.setParameter("id",1);

  q.executeUpdate();

  tx.commit();
  session.close();

  sf.close();

 }
}