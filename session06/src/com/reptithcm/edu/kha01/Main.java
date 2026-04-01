package com.reptithcm.edu.kha01;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo kho vé
        TicketPool roomA = new TicketPool("Phòng A", 10);
        TicketPool roomB = new TicketPool("Phòng B", 10);

        // Khởi tạo 2 quầy bán vé
        BookingCounter counter1 = new BookingCounter("Quầy 1", roomA, roomB);
        BookingCounter counter2 = new BookingCounter("Quầy 2", roomA, roomB);

        // nhà cung cấp
        Supplier supplier = new Supplier(roomA, roomB, 1,2000,5);

        // Tạo và chạy Thread -> couter1 và couter2 cùng lúc tranh chấp nguồn tài nguyên là tickets của cùng RoomA và B
        Thread t1 = new Thread(counter1);
        Thread t2 = new Thread(counter2);
        Thread t3 = new Thread(supplier);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Tổng kết
        System.out.println("------------------------------------");
        System.out.println("TỔNG KẾT:");
        System.out.println("Số vé Quầy 1 đã bán: " + counter1.getSoldCount());
        System.out.println("Số vé Quầy 2 đã bán: " + counter2.getSoldCount());
        System.out.println("Số vé còn lại ở Phòng A: " + (roomA.hasTicket() ? "Còn" : "Hết"));
        System.out.println("Số vé còn lại ở Phòng B: " + (roomB.hasTicket() ? "Còn" : "Hết"));
    }
}
