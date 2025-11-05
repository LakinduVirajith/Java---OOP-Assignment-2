package src;

public abstract class Payment implements Payable{
    public double amount;
    public String currency;
    public String status;
    public String referenceId;

    public Payment(double amount, String currency){
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
        this.referenceId = "TXN-1001";
    }

    public abstract void processPayment();

    public void generateReceipt(){
        System.out.println("Receipt for amount X currency Y");
    }

    public void markAsCompleted(){
        this.status = "COMPLETED";
    }

    @Override
    public String getReference(){
        return this.referenceId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}