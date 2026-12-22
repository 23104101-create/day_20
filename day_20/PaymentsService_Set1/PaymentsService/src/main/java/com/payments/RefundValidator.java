package com.payments;

/** Contains validation rules for payment refunds. */
public class RefundValidator {

    public boolean isValidRefund(Payment payment, double refundAmount) {
        if (payment == null) {
            return false;
        }

        if (!"SUCCESS".equalsIgnoreCase(payment.getStatus())) {
            return false;
        }

        return refundAmount > 0 && refundAmount <= payment.getAmount();
    }
}
