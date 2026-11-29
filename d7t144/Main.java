public class Main {

    public static void main(String[] args) {

        CustomerManager manager =
                new CustomerManager();

        manager.loadCustomers();

        manager.displayCustomers();

        manager.searchCustomer(102);

        manager.firstAndLastCustomer();

        manager.updatePhoneNumber(
                102,
                "9876543210");

        System.out.println(
                "\nAfter Update");

        manager.displayCustomers();

        manager.totalCustomers();
    }
}
