public class Main {

    public static void main(String[] args) {

        CategoryManager manager =
                new CategoryManager();

        manager.loadCategories();

        manager.displayCategories();

        manager.searchCategory(
                "Electronics");

        manager.addCategory(
                "Furniture");

        manager.displayCategories();

        manager.removeCategory(
                "Clothing");

        manager.displayCategories();

        manager.totalCategories();
    }
}
