package src;

public class CardPayment extends Payment{
    public String cardNumber;
    public String cardHolderName;
    public String expiryDate;

    public CardPayment(Double amount, String currency, String cardNumber, String cardHolderName, String expiryDate) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment(){
        System.out.println("Authorizing card payment for " + this.cardHolderName + "...");
    }

    @Override
    public boolean validate() {
        return !this.cardNumber.isEmpty() && !this.expiryDate.isEmpty();
    }
}
