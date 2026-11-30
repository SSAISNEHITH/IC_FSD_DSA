
package payment;
public class UpiPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("UPI Payment Successful: Rs."+amount);
    }
}
