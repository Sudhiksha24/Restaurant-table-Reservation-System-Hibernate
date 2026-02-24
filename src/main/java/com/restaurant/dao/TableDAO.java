package com.restaurant.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.restaurant.bean.Table;

public class TableDAO {

    public Table findTable(Session session, String tableID) {
        return session.get(Table.class, tableID);
    }

    public List<Table> viewAllTables(Session session) {

        String hql = "FROM Table";

        Query<Table> query = session.createQuery(hql, Table.class);

        return query.list();
    }

    public void insertTable(Session session, Table table) {
        session.persist(table);
    }

    public void updateStatus(Session session,
                             String tableID,
                             String status) {

        Table table = session.get(Table.class, tableID);

        if (table != null) {
            table.setStatus(status);
            session.merge(table);
        }
    }

    public boolean deleteTable(Session session, String tableID) {

        Table table = session.get(Table.class, tableID);

        if (table == null)
            return false;

        session.remove(table);
        return true;
    }
}
