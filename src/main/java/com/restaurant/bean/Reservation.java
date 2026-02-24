package com.restaurant.bean;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@jakarta.persistence.Table(name = "RESERVATION_TBL")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RESERVATION_ID")
    private int reservationID;

    // 🔥 IMPORTANT: Correct import
    @ManyToOne
    @JoinColumn(name = "TABLE_ID")
    private com.restaurant.bean.Table table;

    @Column(name = "CUSTOMER_NAME")
    private String customerName;

    @Column(name = "PARTY_SIZE")
    private int partySize;

    @Temporal(TemporalType.DATE)
    @Column(name = "RESERVATION_DATE")
    private Date reservationDate;

    @Column(name = "RESERVATION_TIME")
    private String reservationTime;

    @Column(name = "STATUS")
    private String status;

    public Reservation() {}

    // ===== Getters and Setters =====

    public int getReservationID() {
        return reservationID;
    }

    public void setReservationID(int reservationID) {
        this.reservationID = reservationID;
    }

    public com.restaurant.bean.Table getTable() {
        return table;
    }

    public void setTable(com.restaurant.bean.Table table) {
        this.table = table;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public Date getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(Date reservationDate) {
        this.reservationDate = reservationDate;
    }

    public String getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(String reservationTime) {
        this.reservationTime = reservationTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
