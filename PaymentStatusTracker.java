package org.example.PaymentStatusTracker;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class PaymentStatusTracker {
    private final Map<String, PaymentStatus> payments = new ConcurrentHashMap<>();
    private final List<PaymentObserver> observers = new CopyOnWriteArrayList<>();
    private final PaymentStateMachine stateMachine = new PaymentStateMachine();

    // Register observers
    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
    }

    // Create payment
    public void createPayment(String paymentId) {
        payments.put(paymentId, PaymentStatus.INITIATED);
        notifyObservers(new PaymentEvent(paymentId, null, PaymentStatus.INITIATED));
    }

    // Update payment status with validation
    public boolean updateStatus(String paymentId, PaymentStatus newStatus) {
        PaymentStatus currentStatus = payments.get(paymentId);
        if (currentStatus == null) {
            throw new IllegalArgumentException("Payment not found: " + paymentId);
        }

        // Validate transition
        if (!stateMachine.canTransition(currentStatus, newStatus)) {
            System.out.println("Invalid transition: " + currentStatus + " -> " + newStatus);
            return false;
        }

        // Update and notify
        payments.put(paymentId, newStatus);
        notifyObservers(new PaymentEvent(paymentId, currentStatus, newStatus));
        return true;
    }

    private void notifyObservers(PaymentEvent event) {
        observers.forEach(observer -> observer.onStatusChanged(event));
    }

    public PaymentStatus getStatus(String paymentId) {
        return payments.get(paymentId);
    }
}
