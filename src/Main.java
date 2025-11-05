package src;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args){
        CashOnDelivery cashOnDelivery = new CashOnDelivery(1000.00, "LKR", "Galle");
        BankTransfer bankTransfer = new BankTransfer(2000.00, "LKR", "Sampath", "000111-0050", "1056823600");
        CreditCardPayment creditCardPayment = new CreditCardPayment(3000.00, "LKR", "1000-2050", "Lakindu", "10/20", 10000.00);
        DebitCardPayment debitCardPayment = new DebitCardPayment(4000.00, "LKR", "1000-2050", "Lakindu", "10/20", 10000.00);

//        cashOnDelivery.processPayment();
//        cashOnDelivery.generateReceipt();
//
//        bankTransfer.processPayment();
//        bankTransfer.generateReceipt();
//
//        creditCardPayment.processPayment();
//        creditCardPayment.generateReceipt();
//
//        debitCardPayment.processPayment();
//        debitCardPayment.generateReceipt();

        ArrayList<Payment> payments = new ArrayList<>(
//                List.of(cashOnDelivery, bankTransfer, creditCardPayment, debitCardPayment)
        );
        payments.add(cashOnDelivery);
        payments.add(bankTransfer);
        payments.add(creditCardPayment);
        payments.add(debitCardPayment);

        for(Payment p :payments){
            p.processPayment();
            p.generateReceipt();
        }
    }
}
