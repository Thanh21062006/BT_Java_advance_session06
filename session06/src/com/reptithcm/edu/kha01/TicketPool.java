package com.reptithcm.edu.kha01;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    String roomName;
    List<Ticket> tickets;
    int nextTiketIndex = 0;
    private boolean isSupplierFinished = false; // Cờ báo hiệu Supplier đã nghỉ hưu

    public TicketPool (String roomName, int count){
        this.roomName = roomName;
        this.tickets = new ArrayList<>();
        for (int i = 0 ; i < count; i++){
            tickets.add(new Ticket(roomName + "-" + i, roomName));
        }
    }

    // phuong thuc dong bo hoa
    public synchronized Ticket sellTicket(){
        while (nextTiketIndex >= tickets.size() && !isSupplierFinished) {
            try {
                System.out.println(Thread.currentThread().getName() + " đang hết vé, đứng đợi Supplier...");
                wait(); // Ngủ và nhường khóa cho Supplier vào nạp vé
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        if(nextTiketIndex < tickets.size()){
            Ticket t = tickets.get(nextTiketIndex);
            this.nextTiketIndex++;
            t.isSold = true;
            return t;
        }
        return null;
    }

    public synchronized boolean hasTicket(){
        return nextTiketIndex < tickets.size();
    }

    public synchronized void addTicket(int amount){
        for(int i = 0; i < amount; i++){
            int idTicket = this.tickets.size() + i;
            this.tickets.add(new Ticket(this.roomName + "-" + idTicket, roomName));
        }
        System.out.println("He thong phong " + this.roomName + " da them " + amount + " ve");
        notifyAll();
    }
    public synchronized void setSupplierFinished() {
        this.isSupplierFinished = true;
        notifyAll();
    }
}
