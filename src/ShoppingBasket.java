import java.util.*;

public class ShoppingBasket implements Basket{
    private final Map<String, Integer> items = new LinkedHashMap<>();

    @Override
    public void addProduct(String product, int quantity) {
        String key = normalize(product);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше 0!");
        }
        items.merge(key, quantity, Integer::sum);
    }

    @Override
    public void removeProduct(String product) {
        items.remove(normalize(product));
    }

    @Override
    public void updateProductQuantity(String product, int quantity) {
        String key = normalize(product);
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество должно быть больше 0!");
        }
        if (quantity == 0) {
            items.remove(key);
        } else {
            items.put(key, quantity);
        }
    }

    @Override
    public void clear() {
        items.clear();
    }

    @Override
    public List<String> getProducts() {
        return Collections.unmodifiableList(new ArrayList<>(items.keySet()));
    }

    @Override
    public int getProductQuantity(String product) {
        return items.getOrDefault(normalize(product), 0);
    }

    //проверка введенного товара
    private static String normalize(String product) {
        if (product == null) {
            throw new IllegalArgumentException("Продукт не должен быть null");
        }
        String p = product.trim();
        if (p.isEmpty()) {
            throw new IllegalArgumentException("Продукт не должен быть пустым");
        }
        return p;
    }
}
