
package model;
public class StoreEmployee extends User {
    public StoreEmployee(int userId,String userName) {
        super(userId,userName);
    }
    @Override
    public void displayRole() {
        System.out.println("Welcome Employee: "+userName);
        System.out.println("Access: Sales and Inventory Management");
    }
}
