
package payment;
public class CardPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Card Payment Successful: Rs."+amount);
    }
}
