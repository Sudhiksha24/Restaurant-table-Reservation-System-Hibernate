package com.restaurant.dao;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.restaurant.bean.Reservation;

public class ReservationDAO {

    public void saveReservation(Session session, Reservation reservation) {
        session.persist(reservation);
    }

    public boolean cancelReservation(Session session, int reservationID) {

        Reservation reservation = session.get(Reservation.class, reservationID);

        if (reservation == null ||
            !reservation.getStatus().equalsIgnoreCase("ACTIVE")) {
            return false;
        }

        reservation.setStatus("CANCELLED");
        session.merge(reservation);

        return true;
    }

    public boolean hasActiveReservations(Session session, String tableID) {

        String hql = "SELECT COUNT(r) FROM Reservation r " +
                     "WHERE r.table.tableID = :tableID " +
                     "AND r.status = 'ACTIVE'";

        Query<Long> query = session.createQuery(hql, Long.class);
        query.setParameter("tableID", tableID);

        Long count = query.uniqueResult();

        return count != null && count > 0;
    }

    public boolean checkSlotConflict(Session session,
                                     String tableID,
                                     Date date,
                                     String time) {

        String hql = "SELECT COUNT(r) FROM Reservation r " +
                     "WHERE r.table.tableID = :tableID " +
                     "AND r.reservationDate = :date " +
                     "AND r.reservationTime = :time " +
                     "AND r.status = 'ACTIVE'";

        Query<Long> query = session.createQuery(hql, Long.class);
        query.setParameter("tableID", tableID);
        query.setParameter("date", date);
        query.setParameter("time", time);

        Long count = query.uniqueResult();

        return count != null && count > 0;
    }
}
