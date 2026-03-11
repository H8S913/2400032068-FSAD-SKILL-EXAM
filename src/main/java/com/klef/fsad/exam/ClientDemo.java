package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Transport t = new Transport();
        t.id = 2;
        t.name = "Bus";
        t.date = "2026-03-11";
        t.status = "Available";
        t.type = "Public";

        session.save(t);
        tx.commit();

        Query query = session.createQuery("from Transport t where 1=:val");
        query.setParameter("val",1);

        List<Transport> list = query.list();

        for(Transport tr : list)
        {
            System.out.println(tr.id+" "+tr.name+" "+tr.status);
        }

        session.close();
    }
}