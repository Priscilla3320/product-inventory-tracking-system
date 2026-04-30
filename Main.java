import java.util.Scanner;
import java.util.List;

public class Main{
public static void main(String[] args) {

    //Creating object of service class
    // This handles all logic (add, search, filter)

        ProductServices service = new ProductServices();

    //Creating product objects and adding to list Using constructor to initialize values.

        service.addProduct(new Product("Lenovo", "Laptop", "Study Table",1));
        service.addProduct(new Product("Dell", "Wired Mouse", "Study Table",1));
        service.addProduct(new Product("Unknown", "Water Bottle", "Study Table",1));
        service.addProduct(new Product("Vivo", "Smart Phone", "Study Table",2));
        service.addProduct(new Product("Zebronics", "Head Phone", "Drawer",1));
        service.addProduct(new Product("Boat", "Air pods", "Bed",1));
        service.addProduct(new Product("ClassMate", "Unruled Note", "Study Table",4));
        service.addProduct(new Product("Unomax", "Pen", "Drawer",3));
        service.addProduct(new Product("Vivo", "Type - B Charger", "Plug Point",2));
        service.addProduct(new Product("Apsara", "Colouring Kit", "Shelf",1));
        service.addProduct(new Product("Craft Olia PREMIUM", "Fine Art Note", "Shelf",1));
        service.addProduct(new Product("Artist's Corner", "Art Kit", "Drawer",1));
        service.addProduct(new Product("Unknown", "Pink Stapler", "Drawer",1));

        boolean running = true;

    while(running)
    {
        System.out.println("1. Add Product");
        System.out.println("2. View all Products");
        System.out.println("3. Search product");
        System.out.println("4. Filter products");
        System.out.println("5. Low available Products");
        System.out.println("6. Delete ");
        System.out.println("7. Exit");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice)
        {
                    
            case 1:
                System.out.println("Enter product name:");
                String name = sc.nextLine();

                System.out.println("Enter product type:");
                String type = sc.nextLine();

                System.out.println("Enter product place:");
                String place = sc.nextLine();

                System.out.println("Enter product count:");
                 int count = sc.nextInt();
                sc.nextLine();

            
                  Product newProduct = new Product(name, type, place, count);

  
              service.addProduct(newProduct);

              System.out.println("Product added successfully!");
             System.out.println("_____________________________________________________________________________________________");
                  break;

            case 2:
                 //Getting all stored products.
                 // Returned as a list.

                List<Product> products =  service.getAllProducts();

                 for(Product p : products)
                 {
                     //Printing product... Uses toString() method from Product class
                     System.out.println(p);
            
                 }

                System.out.println("_____________________________________________________________________________________________");
                break;
            
            case 3:
                System.out.println("Enter the product name to search: ");
                String productname = sc.nextLine();

                //Calls service method to search product.

                 Product p = service.getProduct(productname);

                //Checking if product exists. Prevents null output

                 if(p!=null)
                 {
                    System.out.println(p);
                 }
                 else
                 {
                   System.out.println("Product not found");
                 }

                System.out.println("_____________________________________________________________________________________________");
                break;
                 
            case 4:
                System.out.println("Enter place to view available products: ");
        
                //User enters place name

                String findproduct = sc.nextLine();

                //Gets all type of products from that specific place

               List<Product> list = service.getProductFromPlace(findproduct);

               //Handles case when no product found.

               if (list.isEmpty())
               {
                  System.out.println("No products found in this place!");
               } 
              else 
               {
                   for (Product p1 : list) 
                   {
                         System.out.println(p1.getType());
                   }
               }

                System.out.println("_____________________________________________________________________________________________");
            break;
        
            case 5:
                 //Asking user if they want low stock products
        
                 System.out.println("Display low stock products? (yes/no) : ");
                 String Suggestion = sc.nextLine();
                 if(Suggestion.equalsIgnoreCase("yes"))
                 {
                    System.out.println("The Least available Products are,");

                   //Returns products with low quantity.

                    List<Product> lp = service.leastProductFromCount();
                    for(Product p2: lp)
                    {
                       System.out.print(p2.getType()+" ");  
                       System.out.println(p2.getCount());  
                    }
                 }

                System.out.println("_____________________________________________________________________________________________");
                break;
            
            case 6:

                   System.out.println("Enter product type to delete :");
                   String typename = sc.nextLine();
            
                   List<Product> del = service.deleteByType(typename);
                   if (del.isEmpty())
                   {
                      System.out.println("No products found in this type to delete.");
                   } 
                   else 
                   {
                      System.out.println("The product is deleted successfully.");
                      System.out.println("The Updated product lists are,");
                      for (Product p3 : del) 
                      {
                     
                      System.out.println(p3);

                       }
                   }
            

                

                 System.out.println("_____________________________________________________________________________________________");
                 break;
            

            case 7:
                running = false;
                System.out.println("Exiting.....");
                break;
    
            
            default: 
                System.out.println("Invalid choice");
}

}
}
}