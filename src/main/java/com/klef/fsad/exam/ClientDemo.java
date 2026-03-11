package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Delivery d = new Delivery();
  d.setId(1);
  d.setName("Laptop Delivery");
  d.setDate(new Date());
  d.setStatus("Shipped");
  d.setAddress("Hyderabad");

  session.save(d);

  tx.commit();

  System.out.println("Record Inserted");

  Transaction tx2 = session.beginTransaction();

  String hql = "delete from Delivery where id=?1";

  Query q = session.createQuery(hql);
  q.setParameter(1,1);

  int result = q.executeUpdate();

  tx2.commit();

  System.out.println(result+" Record Deleted");

  session.close();
  sf.close();
 }
}