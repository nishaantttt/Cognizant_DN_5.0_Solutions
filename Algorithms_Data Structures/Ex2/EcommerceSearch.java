import java.util.Arrays;
import java.util.Comparator;

class Product {
    int productId;
    String productName;
    String category;

    public Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }
}

public class EcommerceSearch {
    public static int linearSearch(Product[] products, int targetId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].productId == targetId) return i;
        }
        return -1;
    }

    public static int binarySearch(Product[] products, int targetId) {
        int left = 0, right = products.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (products[mid].productId == targetId) return mid;
            if (products[mid].productId < targetId) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Product[] catalog = {
            new Product(103, "Laptop", "Electronics"),
            new Product(101, "Mouse", "Electronics"),
            new Product(105, "Desk", "Furniture")
        };

        // Linear Search
        System.out.println("Linear Search Index: " + linearSearch(catalog, 101));

        // Binary Search requires sorted array
        Arrays.sort(catalog, Comparator.comparingInt(p -> p.productId));
        System.out.println("Binary Search Index: " + binarySearch(catalog, 101));
    }
}