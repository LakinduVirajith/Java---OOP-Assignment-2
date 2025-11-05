package src;

public class CreditCardPayment extends CardPayment implements Discount{
    public double creditLimit;
    public double discount;

    public CreditCardPayment(Double amount, String currency, String cardNumber, String cardHolderName, String expiryDate, double creditLimit) {
        super(amount, currency, cardNumber, cardHolderName, expiryDate);
        this.creditLimit = creditLimit;
    }

    @Override
    public void processPayment(){
        System.out.println("Charging credit card with limit " + this.creditLimit + " for amount " + super.amount);
    }

    public void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }

    @Override
    public double applyDiscount(double percent) {
        this.discount = super.amount * (percent/100);
        return this.discount;
    }

    @Override
    public double finalAmount() {
        return super.amount - this.discount;
    }
}
