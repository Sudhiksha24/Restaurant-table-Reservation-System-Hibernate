package com.restaurant.app;

import java.util.Date;
import java.util.Scanner;

import com.restaurant.bean.Table;
import com.restaurant.service.ReservationService;

public class RestaurantMain {

    private static ReservationService service = new ReservationService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==== RESTAURANT TABLE RESERVATION SYSTEM ====");

        while (true) {

            System.out.println("\n1. Add New Table");
            System.out.println("2. View Table Details");
            System.out.println("3. Reserve Table");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Remove Table");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {

                switch (choice) {

                    case 1:
                        addTable();
                        break;

                    case 2:
                        viewTable();
                        break;

                    case 3:
                        reserveTable();
                        break;

                    case 4:
                        cancelReservation();
                        break;

                    case 5:
                        removeTable();
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");

                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    private static void addTable() throws Exception {

        Table table = new Table();

        System.out.print("Enter Table ID: ");
        table.setTableID(sc.nextLine());

        System.out.print("Enter Capacity: ");
        table.setCapacity(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Location (Indoor/Outdoor/Window): ");
        table.setLocation(sc.nextLine());

        table.setStatus("Available");

        boolean result = service.addNewTable(table);

        System.out.println(result ? "Table Added Successfully!" : "Failed to Add Table");
    }

    private static void viewTable() throws Exception {

        System.out.print("Enter Table ID: ");
        String id = sc.nextLine();

        Table table = service.viewTableDetails(id);

        if (table == null) {
            System.out.println("Table Not Found!");
        } else {
            System.out.println("\nTable ID: " + table.getTableID());
            System.out.println("Capacity: " + table.getCapacity());
            System.out.println("Location: " + table.getLocation());
            System.out.println("Status: " + table.getStatus());
        }
    }

    private static void reserveTable() throws Exception {

        System.out.print("Enter Table ID: ");
        String tableID = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Party Size: ");
        int size = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Time (HH:MM): ");
        String time = sc.nextLine();

        Date date = new Date(); // current date

        boolean result = service.reserveTable(tableID, name, size, date, time);

        System.out.println(result ? "Reservation Successful!" : "Reservation Failed!");
    }

    private static void cancelReservation() throws Exception {

        System.out.print("Enter Reservation ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean result = service.cancelReservation(id);

        System.out.println(result ? "Reservation Cancelled!" : "Cancellation Failed!");
    }

    private static void removeTable() throws Exception {

        System.out.print("Enter Table ID: ");
        String id = sc.nextLine();

        boolean result = service.removeTable(id);

        System.out.println(result ? "Table Removed!" : "Cannot Remove Table!");
    }
}
