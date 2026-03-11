package org.example.PaymentStatusTracker;

public class AuditLogObserver implements PaymentObserver {
    @Override
    public void onStatusChanged(PaymentEvent event) {
        System.out.println("📝 Audit: " + event.getFromStatus() + " -> " + event.getToStatus());
    }
}
