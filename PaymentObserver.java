package org.example.PaymentStatusTracker;


public interface PaymentObserver {
    void onStatusChanged(PaymentEvent event);
}
