import java.util.Scanner;
import java.util.List;


public class Main{
public static void main(String[] args) throws Exception {

    //Creating object of service class
    // This handles all logic (add, search, filter)

        ProductServices service = new ProductServices();
       

        boolean running = true;
        Scanner sc = new Scanner(System.in);
    while(running)
    {
        System.out.println("1. Add Product");
        System.out.println("2. View all Products");
        System.out.println("3. Search product");
        System.out.println("4. Filter products");
        System.out.println("5. Low available Products");
        System.out.println("6. Delete Product");
        System.out.println("7. Update Product");
        System.out.println("8. Exit");

       int choice =0;
       try{
         choice = sc.nextInt();
        sc.nextLine();
       }
       catch(Exception e)
       {
        System.out.println("Invalid input! Please enter the number from 1-7: ");
        sc.nextLine();
        continue;
       }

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

            
                  Product newProduct = new Product(0, name, type, place, count);

  
              service.addProduct(newProduct);

              System.out.println("Product added successfully!");
             System.out.println("=====================================================");
                  break;

            case 2:
                 //Getting all stored products.
                 // Returned as a list.

                List<Product> Products =  service.getAllProducts();

                 for(Product p : Products)
                 {
                     //Printing product... Uses toString() method from Product class
                     System.out.println(p);
            
                 }

                System.out.println("=====================================================");
                break;
            
            case 3:
                System.out.println("Enter the product name to search: ");
                String productname = sc.nextLine();

                //Calls service method to search product.

                 List<Product> result = service.getProductByName(productname);

                //Checking if product exists. Prevents null output

                 if(result.isEmpty())
                 {
                    System.out.println("No product found.");
                 }
                 else
                 {
                    for(Product p : result)
                    {
                        System.out.println(p);
                    }
                 }

                System.out.println("=====================================================");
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

                System.out.println("=====================================================");
            break;
        
            case 5:
                 //Asking user if they want low stock products
        
               
                    System.out.println("The Least available Products are,");

                   //Returns products with low quantity.

                    List<Product> p = service.leastProductFromCount();
                    for(Product p2: p)
                    {
                       System.out.print(p2.getType()+" ");  
                       System.out.println(p2.getCount());  
                    }
                

                System.out.println("=====================================================");
                break;
            
            case 6:

                   System.out.println("Enter product type to delete :");
                   String typename = sc.nextLine();
                   System.out.println("Enter product place to delete :");
                   String placename = sc.nextLine();
            
                  boolean deleted = service.deleteByType(typename, placename);
                   if (deleted)
                   {
                      System.out.println("Product deleted Successfully.");
                      System.out.println("Updated List: ");
                      for(Product p1 : service.getAllProducts())
                      {
                        System.out.println(p1);
                      }
                   } 
                   else 
                   {
                      System.out.println("No product found with this type.");
                   }
                 System.out.println("=====================================================");
                 break;
            case 7:
                System.out.println("Enter Product Name: ");  
                String pname= sc.nextLine();
                System.out.println("What do you want to update? ");
                System.out.println("1.Location");
                System.out.println("2.Count");   
                int updateChoice = sc.nextInt();
                sc.nextLine();

                boolean updated = false;
                if(updateChoice ==1)
                {
                    System.out.println("Enter New Location: ");
                    String location = sc.nextLine();
                    updated = service.updateProduct(pname,1, location,0);

                }
                else if(updateChoice == 2)
                {
                    System.out.println("Enter new Count: ");
                    int countofProduct = sc.nextInt();
                    sc.nextLine();
                    updated = service.updateProduct(pname, 2, "", countofProduct);
                }
                else
                {
                    System.out.println("Invalid Choice");
                    break;
                }
                if(updated)
                {
                    System.out.println("Product Updated Successfully");
                    
                }
                else
                {
                    System.out.println("Product Not Found");
                }
                break;
            case 8:
                running = false;
                System.out.println("Exiting.....");
                break;
    
            
            default: 
                System.out.println("Invalid choice");
}

}
sc.close();
}
}