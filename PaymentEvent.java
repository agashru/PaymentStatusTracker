package org.example.PaymentStatusTracker;

public class PaymentEvent {
    private final String paymentId;
    private final PaymentStatus fromStatus;
    private final PaymentStatus toStatus;
    private final long timestamp;

    public PaymentEvent(String paymentId, PaymentStatus from, PaymentStatus to) {
        this.paymentId = paymentId;
        this.fromStatus = from;
        this.toStatus = to;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters only
    public PaymentStatus getToStatus() { return toStatus; }
    public PaymentStatus getFromStatus() { return fromStatus; }
}
