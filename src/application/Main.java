import entities.enums.*;


void main() throws ParseException {

    Locale.setDefault(Locale.US);

    Scanner sc = new Scanner(System.in);

    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


    System.out.println("Enter client data: ");

    System.out.print("Name: ");

    String name = sc.nextLine();

    System.out.print("Email: ");

    String email = sc.nextLine();

    System.out.print("Birth date (DD/MM/YYY): ");

    Date birthDate = sdf.parse(sc.next());


    Client client = new Client(name, email, birthDate);


    System.out.println("Enter data order: ");

    System.out.print("Status: ");

    OrderStatus status = OrderStatus.valueOf(sc.next());


    Order order = new Order(new Date(), status, client);


    System.out.print("How many items to this order? ");

    int n = sc.nextInt();


    for (int i=1; i<=n; i++){

        System.out.println("Enter #" + i + " item data: ");

        System.out.print("Product name: ");

        sc.nextLine();

        String productName = sc.nextLine();

        System.out.print("Product price: ");

        double productPrice = sc.nextDouble();

        System.out.print("Quantity: ");

        int quantity = sc.nextInt();


        Product product = new Product(productName, productPrice);


        OrderItem item = new OrderItem(quantity, productPrice, product);


        order.addItem(item);

    }


    System.out.println();

    System.out.println("Order summary: ");

    System.out.println(order);


    sc.close();

} 