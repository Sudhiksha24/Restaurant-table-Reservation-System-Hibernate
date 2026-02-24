package com.restaurant.service;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.util.ActiveReservationException;
import com.kce.util.TableUnavailableException;
import com.kce.util.ValidationException;
import com.restaurant.bean.Reservation;
import com.restaurant.bean.Table;
import com.restaurant.dao.ReservationDAO;
import com.restaurant.dao.TableDAO;
import com.kce.util.HibernateUtil;

public class ReservationService {

    private TableDAO tableDAO = new TableDAO();
    private ReservationDAO reservationDAO = new ReservationDAO();

    public Table viewTableDetails(String tableID) throws Exception {

        if (tableID == null || tableID.trim().isEmpty())
            throw new ValidationException("Table ID cannot be empty");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Table.class, tableID);
        }
    }

    public List<Table> viewAllTables() throws Exception {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return tableDAO.viewAllTables(session);
        }
    }

    public boolean addNewTable(Table table) throws Exception {

        if (table == null)
            throw new ValidationException("Table object is null");

        if (table.getTableID() == null || table.getTableID().trim().isEmpty())
            throw new ValidationException("Table ID required");

        if (table.getCapacity() <= 0)
            throw new ValidationException("Capacity must be greater than 0");

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            if (session.get(Table.class, table.getTableID()) != null)
                throw new ValidationException("Table ID already exists");

            session.persist(table);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public boolean removeTable(String tableID) throws Exception {

        if (tableID == null || tableID.trim().isEmpty())
            throw new ValidationException("Table ID required");

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            if (reservationDAO.hasActiveReservations(session, tableID))
                throw new ActiveReservationException(
                        "Cannot remove table with ACTIVE reservations");

            Table table = session.get(Table.class, tableID);

            if (table == null)
                return false;

            session.remove(table);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public boolean reserveTable(String tableID,
                                String customerName,
                                int partySize,
                                Date date,
                                String time) throws Exception {

        if (tableID == null || tableID.trim().isEmpty())
            throw new ValidationException("Table ID required");

        if (customerName == null || customerName.trim().isEmpty())
            throw new ValidationException("Customer name required");

        if (partySize <= 0)
            throw new ValidationException("Invalid party size");

        if (date == null)
            throw new ValidationException("Reservation date required");

        if (time == null || time.trim().isEmpty())
            throw new ValidationException("Reservation time required");

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Table table = session.get(Table.class, tableID);

            if (table == null)
                return false;

            if (!table.getStatus().equalsIgnoreCase("Available"))
                throw new TableUnavailableException("Table is unavailable");

            if (partySize > table.getCapacity())
                return false;

            if (reservationDAO.checkSlotConflict(session, tableID, date, time))
                throw new TableUnavailableException(
                        "Table already reserved for this slot");

            Reservation reservation = new Reservation();
            reservation.setTable(table);
            reservation.setCustomerName(customerName);
            reservation.setPartySize(partySize);
            reservation.setReservationDate(date);
            reservation.setReservationTime(time);
            reservation.setStatus("ACTIVE");

            reservationDAO.saveReservation(session, reservation);

            table.setStatus("Unavailable");
            session.merge(table);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public boolean cancelReservation(int reservationID) throws Exception {

        if (reservationID <= 0)
            throw new ValidationException("Invalid reservation ID");

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            boolean result = reservationDAO.cancelReservation(session, reservationID);

            tx.commit();
            return result;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
