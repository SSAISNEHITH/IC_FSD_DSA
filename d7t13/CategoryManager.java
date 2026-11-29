import java.sql.*;
import java.util.HashSet;

public class CategoryManager {

    HashSet<String> categories =
            new HashSet<>();

    // Load categories from database
    public void loadCategories() {

        String sql = "SELECT * FROM products";

        try (Connection con =
                     DBConnection.getConnection();
             Statement st =
                     con.createStatement();
             ResultSet rs =
                     st.executeQuery(sql)) {

            while (rs.next()) {

                categories.add(
                        rs.getString("category"));
            }

            System.out.println(
                    "Categories Loaded");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Unique Categories
    public void displayCategories() {

        System.out.println(
                "\nUnique Categories");

        for (String category : categories) {

            System.out.println(category);
        }
    }

    // Search Category
    public void searchCategory(
            String category) {

        if (categories.contains(category)) {

            System.out.println(
                    category + " Exists");
        } else {

            System.out.println(
                    category + " Not Found");
        }
    }

    // Add Category
    public void addCategory(
            String category) {

        categories.add(category);

        System.out.println(
                category + " Added");
    }

    // Remove Category
    public void removeCategory(
            String category) {

        if (categories.remove(category)) {

            System.out.println(
                    category + " Removed");
        } else {

            System.out.println(
                    "Category Not Found");
        }
    }

    // Total Categories
    public void totalCategories() {

        System.out.println(
                "\nTotal Categories : "
                        + categories.size());
    }
}