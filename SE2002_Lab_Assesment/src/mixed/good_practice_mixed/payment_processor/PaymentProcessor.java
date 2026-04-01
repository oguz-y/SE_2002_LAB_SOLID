public class PaymentProcessor {
    private PaymentGateway gateway;
    private Logger logger;

   
    public PaymentProcessor(PaymentGateway gateway, Logger logger) {
        this.gateway = gateway;
        this.logger = logger;
    }

    public void pay(double amount) {
        gateway.execute(amount); 
        logger.log("Paid: " + amount); 
    }
}