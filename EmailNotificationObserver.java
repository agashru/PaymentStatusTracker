package org.example.PaymentStatusTracker;

public class EmailNotificationObserver implements PaymentObserver {
    @Override
    public void onStatusChanged(PaymentEvent event) {
        System.out.println("📧 Email: Payment " + event.getToStatus());
    }
}
