package entities.enums;

public class OrderItem {

    private Integer quantity;
    private double price;

    private Product product;

    public double subTotal(){
        return price * quantity;
    }


}
