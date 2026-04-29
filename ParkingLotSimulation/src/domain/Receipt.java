package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Receipt {
    private  UUID ticketId;

    public Receipt(UUID ticketId, LocalDateTime exitId, double totalFee, PayementStatus payementStatus, UUID id) {
        this.ticketId = ticketId;
        this.exitId = exitId;
        this.totalFee = totalFee;
        this.payementStatus = PayementStatus.PENDING;
        this.id = id;
    }

    private LocalDateTime exitId;
    private double totalFee;
    private PayementStatus payementStatus;

    private UUID id;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }

    public LocalDateTime getExitId() {
        return exitId;
    }

    public void setExitId(LocalDateTime exitId) {
        this.exitId = exitId;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }

    public PayementStatus getPayementStatus() {
        return payementStatus;
    }
    public void markAsPaid(){
        this.payementStatus = PayementStatus.SUCCESS;
    }
    public void markAsFailed(){
        this.payementStatus = PayementStatus.FAILED;
    }
}
