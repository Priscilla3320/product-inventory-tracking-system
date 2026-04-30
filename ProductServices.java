import java.util.List;
import java.util.ArrayList;

//Contains business logic and operations

public class ProductServices {

// Creating a Dynamic list to store products and retrieve in easier way. 

    List<Product> products = new ArrayList<>();

   //To add the products (name, type, place, count) to the list.
   public void addProduct(Product p)
   {
    products.add(p);

   }
   // To get all the products from the list "products".
    public List<Product> getAllProducts()

    {
        return products;
    }

    // To get a product information through it's name.
    public Product getProduct(String name)
    {
        for(Product p : products)
        {
            if(p.getName().equalsIgnoreCase(name))
            
                return p;
            
        }
        return null;
    }

    //To get the list of products type which are present in the specific place.
    public List<Product>  getProductFromPlace(String place)
    {
        List <Product> result = new ArrayList<>();

       for(Product p : products)
       {
        if(p.getPlace().equalsIgnoreCase(place))
        {
            result.add(p);
        }
       
       }
        return result;
      
    }

    //To get the least available products 
    public List<Product> leastProductFromCount()
    {
        List<Product> lprod = new ArrayList<>();
        for(Product p : products)
        {
            if(p.getCount()<2)
            {
                lprod.add(p);
            }
            
        }
        return lprod;
    }
    public List<Product> deleteByType(String type)
    {
        List<Product> remainingproducts = new ArrayList<>();
        List<Product> deleted = new ArrayList<>();
        for(Product p : products)
        {
            if(p.getType().equalsIgnoreCase(type))
            {
                deleted.add(p);
            }
            else{
                remainingproducts.add(p);
            }
        }
      products = remainingproducts;
      return products;
    }
}
