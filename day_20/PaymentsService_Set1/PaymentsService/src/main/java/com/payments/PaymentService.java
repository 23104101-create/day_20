package com.payments;

/** Demonstrates basic payment and refund validation. */
public class PaymentService {

    public static void main(String[] args) {
        Payment payment = new Payment("PAY-1001", 1500.00, "SUCCESS");
        RefundValidator validator = new RefundValidator();
        double requestedRefund = 500.00;

        if (validator.isValidRefund(payment, requestedRefund)) {
            System.out.println("Refund request is valid for payment "
                    + payment.getPaymentId());
        } else {
            System.out.println("Refund request is invalid.");
        }
    }
}
