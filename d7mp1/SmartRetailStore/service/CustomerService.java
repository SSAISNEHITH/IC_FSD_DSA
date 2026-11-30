
package service;
import dao.CustomerDAO;
import interfaces.CustomerOperations;
import java.util.*;
import model.Customer;
public class CustomerService implements CustomerOperations {
    private CustomerDAO dao=new CustomerDAO();
    private Scanner sc;
public CustomerService(Scanner sc) {
    this.sc=sc;
}@Override
    public void addCustomer() {
        System.out.print("Enter Customer Name: ");
        String name=sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone=sc.nextLine();
        System.out.print("Enter Email: ");
        String email=sc.nextLine();
        System.out.print("Enter City: ");
        String city=sc.nextLine();
        Customer c=new Customer(0,name,phone,email,city);
        if(dao.addCustomer(c)) System.out.println("Customer Registered Successfully");
        else System.out.println("Registration Failed. Check Phone Number");
    }
    @Override
    public void viewCustomers() {
        ArrayList<Customer> list=dao.getAllCustomers();
        System.out.println("ID\tNAME\tPHONE\tEMAIL\tCITY");
        for(Customer c:list) {
            System.out.println(c.getCustomerId()+"\t"+c.getCustomerName()+"\t"+c.getPhone()+"\t"+c.getEmail()+"\t"+c.getCity());
        }
    }
    @Override
    public void searchCustomer(int id) {
        Customer c=dao.searchCustomer(id);
        if(c==null) {
            System.out.println("Customer Not Found");
            return;
        }
        display(c);
    }
    public void searchByPhone() {
        System.out.print("Enter Phone Number: ");
        String phone=sc.nextLine();
        Customer c=dao.searchByPhone(phone);
        if(c==null) System.out.println("Customer Not Found");
        else display(c);
    }
    @Override
    public void updateCustomer(int id) {
        Customer old=dao.searchCustomer(id);
        if(old==null) {
            System.out.println("Customer Not Found");
            return;
        }
        System.out.print("Enter New Name: ");
        String name=sc.nextLine();
        System.out.print("Enter New Phone: ");
        String phone=sc.nextLine();
        System.out.print("Enter New Email: ");
        String email=sc.nextLine();
        System.out.print("Enter New City: ");
        String city=sc.nextLine();
        Customer c=new Customer(id,name,phone,email,city);
        if(dao.updateCustomer(c)) System.out.println("Customer Updated");
        else System.out.println("Update Failed");
    }
    @Override
    public void deleteCustomer(int id) {
        if(dao.deleteCustomer(id)) System.out.println("Customer Deleted");
        else System.out.println("Customer Not Found or Has Sales Records");
    }
    public void displayByCity() {
        System.out.print("Enter City: ");
        String city=sc.nextLine();
        ArrayList<Customer> list=dao.getCustomersByCity(city);
        for(Customer c:list) display(c);
        if(list.isEmpty()) System.out.println("No Customers Found");
    }
    public void displayCount() {
        System.out.println("Total Customers: "+dao.getCustomerCount());
    }
    private void display(Customer c) {
        System.out.println("ID: "+c.getCustomerId());
        System.out.println("Name: "+c.getCustomerName());
        System.out.println("Phone: "+c.getPhone());
        System.out.println("Email: "+c.getEmail());
        System.out.println("City: "+c.getCity());
    }
}
