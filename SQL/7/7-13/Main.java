class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // 1. Retrieve Products From Database

        System.out.println("========== RETRIEVE PRODUCTS ==========");

        dao.retrieveProducts();

        // 2. Display Unique Categories

        dao.displayCategories();

        // 3. Search Category

        System.out.println("\n========== SEARCH CATEGORY ==========");

        dao.searchCategory("Electronics");

        // 4. Add New Category

        System.out.println("\n========== ADD CATEGORY ==========");

        dao.addCategory("Furniture");

        // Display After Adding

        dao.displayCategories();

        // 5. Remove Category

        System.out.println("\n========== REMOVE CATEGORY ==========");

        dao.removeCategory("Clothing");

        // Display After Removing

        dao.displayCategories();

        // 6. Display Total Unique Categories

        System.out.println("\n========== TOTAL CATEGORIES ==========");

        dao.displayTotalCategories();
    }
}