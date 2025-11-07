public class Main {
    public static void main(String[] args) {
        ShoppingBasket basket = new ShoppingBasket();

        basket.addProduct("Яблоко", 2);
        basket.addProduct("Чипсы", 3);
        System.out.println("После добавления: " + basket.getProducts());
        System.out.println("Яблоко=" + basket.getProductQuantity("Яблоко")
                + ", Чипсы=" + basket.getProductQuantity("Чипсы"));

        basket.addProduct("Яблоко", 5);
        System.out.println("После повторного добавления Яблоко(+5): Яблоко="
                + basket.getProductQuantity("Яблоко"));

        basket.removeProduct("Яблоко");
        System.out.println("После удаления яблок: " + basket.getProducts());

        basket.clear();
        System.out.println("После удаления всей корзины: " + basket.getProducts());
    }
}