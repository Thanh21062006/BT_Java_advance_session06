package com.reptithcm.edu.kha01;

public class Supplier implements Runnable {
    TicketPool ticketPoolA;
    TicketPool ticketPoolB;
    int supplyCount;
    int interval;
    int round;

    int checkRound = 0;

    public Supplier(TicketPool ticketPoolA, TicketPool ticketPoolB, int supplyCount, int interval, int round) {
        this.ticketPoolA = ticketPoolA;
        this.ticketPoolB = ticketPoolB;
        this.supplyCount = supplyCount;
        this.interval = interval;
        this.round = round;
    }

    @Override
    public void run() {
        for (int i = 0; i < round; i++) {
            ticketPoolA.addTicket(supplyCount);
            ticketPoolB.addTicket(supplyCount);
            this.checkRound++;
            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        ticketPoolA.setSupplierFinished();
        ticketPoolB.setSupplierFinished();

    }


    public boolean checkRound(){
        return this.checkRound >= round;
    }

}
