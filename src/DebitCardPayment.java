package src;

public class DebitCardPayment extends CardPayment implements Discount{
    public double availableBalance;
    public double discount;

    public DebitCardPayment(Double amount, String currency, String cardNumber, String cardHolderName, String expiryDate, double availableBalance) {
        super(amount, currency, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;
    }

    @Override
    public void processPayment(){
        System.out.println("Debiting from account balance " + this.availableBalance + " for amount " + super.amount);
    }

    public void checkSufficientBalance(){
        System.out.println("Checking if balance covers amount");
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
