package ci553.happyshop.catalogue;

import java.util.ArrayList;

public class Trolley {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        for (Product p: products){
            if(product.getProductId().equals(p.getProductId())){
                p.setOrderedQuantity(p.getOrderedQuantity()+product.getOrderedQuantity());
                return;
            }
        }
        Product copy = new Product(product.getProductId(),
                product.getProductDescription(),
                product.getUnitPrice());
        products.add(copy); // product is appended to the end of the trolley
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void clear() {
        products.clear();
    }
}
