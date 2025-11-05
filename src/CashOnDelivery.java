package src;

public class CashOnDelivery extends Payment{
    public String deliveryAddress;

    public CashOnDelivery(Double amount, String currency, String deliveryAddress) {
        super(amount, currency);
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void processPayment(){
        System.out.println("Cash will be collected at delivery address: " + this.deliveryAddress);
    }

    @Override
    public boolean validate() {
        return true;
    }
}
