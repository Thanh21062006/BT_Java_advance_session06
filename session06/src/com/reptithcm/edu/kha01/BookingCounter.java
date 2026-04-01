package com.reptithcm.edu.kha01;

import java.util.Random;

public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool poolA;
    private TicketPool poolB;
    private int soldCount = 0;
    Random random = new Random();


    public BookingCounter(String counterName, TicketPool poolA, TicketPool poolB) {
        this.counterName = counterName;
        this.poolA = poolA;
        this.poolB = poolB;
    }

    @Override
    public void run() {
        // Chạy cho đến khi cả 2 phòng đều hết vé
        while (poolA.hasTicket() || poolB.hasTicket()) {
            Ticket sold = null;

            // Chọn ngẫu nhiên phòng để bán
            if (random.nextBoolean()) {
                sold = poolA.sellTicket();
                if (sold == null) sold = poolB.sellTicket(); // Nếu A hết, thử sang B
            } else {
                sold = poolB.sellTicket();
                if (sold == null) sold = poolA.sellTicket(); // Nếu B hết, thử sang A
            }

            if (sold != null) {
                soldCount++;
                System.out.println(counterName + " đã bán vé: " + sold.ticketId);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        }
    }

    public int getSoldCount() {
        return soldCount;
    }

}
