interface ProductOperations {
  void addProduct(Product product);

  void viewProducts();

  void searchProduct(int productId);

  void updateProduct(int productId, Product product);

  void deleteProduct(int productId);
}
