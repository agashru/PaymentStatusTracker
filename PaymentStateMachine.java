package org.example.PaymentStatusTracker;

import java.util.Map;
import java.util.Set;

public class PaymentStateMachine {
    private static final Map<PaymentStatus, Set<PaymentStatus>> TRANSITIONS = Map.of(
            PaymentStatus.INITIATED, Set.of(PaymentStatus.VALIDATED, PaymentStatus.FAILED),
            PaymentStatus.VALIDATED, Set.of(PaymentStatus.AUTHORIZED, PaymentStatus.FAILED),
            PaymentStatus.AUTHORIZED, Set.of(PaymentStatus.CAPTURED, PaymentStatus.FAILED),
            PaymentStatus.CAPTURED, Set.of(PaymentStatus.SETTLED, PaymentStatus.REFUNDED),
            PaymentStatus.SETTLED, Set.of(PaymentStatus.REFUNDED)
    );

    public boolean canTransition(PaymentStatus from, PaymentStatus to) {
        Set<PaymentStatus> allowed = TRANSITIONS.get(from);
        return allowed != null && allowed.contains(to);
    }
}
