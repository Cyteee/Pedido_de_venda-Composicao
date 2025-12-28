package entities.enums;


public class OrderItem {


    private Integer quantity;

    private double price;


    private Product product;


    public OrderItem(int quantity, double productPrice, Product product) {

        this.quantity = quantity;

        this.price = price;

        this.product = product;

    }


    public double subTotal(){

        return price * quantity;

    }


    public Integer getQuantity() {

        return quantity;

    }


    public OrderItem setQuantity(Integer quantity) {

        this.quantity = quantity;

        return this;

    }


    public double getPrice() {

        return price;

    }


    public OrderItem setPrice(double price) {

        this.price = price;

        return this;

    }


    public Product getProduct() {

        return product;

    }


    public OrderItem setProduct(Product product) {

        this.product = product;

        return this;

    }


    @Override

    public String toString() {

        return getProduct().getName()

                + ", $"

                + String.format("%.2f", price)

                + ", Quantity: "

                + quantity

                + ", Subtotal: $"

                + String.format("%.2f", subTotal());

    }

} 