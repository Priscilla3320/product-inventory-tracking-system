import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//Contains business logic and operations

public class ProductServices {

  public void addProduct(Product p)
  throws Exception{
    String sql = "Insert INTO products(name, type, place, count) VALUES(?, ?, ?, ?)";
    try (Connection con = DataBaseHelper.getConnection();
    PreparedStatement ps = con.prepareStatement(sql))
    {
    ps.setString(1, p.getName());
    ps.setString(2, p.getType());
    ps.setString(3, p.getPlace());
    ps.setInt(4, p.getCount());

    ps.executeUpdate();
    }
  }
   
    public List<Product> getAllProducts()
    {
      List<Product> result = new ArrayList<>();
      String sql = "SELECT * FROM products";
      try(Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery())
        {
        while(rs.next())
        {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String type = rs.getString("type");
            String place = rs.getString("place");
            int count = rs.getInt("count");
            Product p = new Product(id, name, type, place, count);
            result.add(p);

        }

      }
      catch(Exception e)
      {
         System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
      }
      return result;
    }


    public List<Product> getProductByName(String name)
    {
        List<Product> result = new ArrayList<>();
       String sql = "SELECT * FROM products WHERE name = ?";
       try (Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql))
        {
        ps.setString(1, name);
        try(ResultSet rs = ps.executeQuery())
        {
        while(rs.next())
        {
            int id = rs.getInt("id");
            String productName =  rs.getString("name");
            String type =  rs.getString("type");
            String place =  rs.getString("place");
            int count =  rs.getInt("count");

            Product p = new Product(id,productName, type, place, count);
            result.add(p);
            
        }
        }
          
    }
        catch(Exception e)
        {
         System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
        }

       return result;
    }

    
    public List<Product>  getProductFromPlace(String place)
    {
       List<Product> result = new ArrayList<>();
       String sql = "SELECT * FROM products WHERE place = ?";
       try(Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql))
        {
        ps.setString(1, place);
        try(ResultSet rs = ps.executeQuery())
        {
        while(rs.next())
        {
            int id = rs.getInt("id");
            String productName =  rs.getString("name");
            String type =  rs.getString("type");
            String Productplace =  rs.getString("place");
            int count =  rs.getInt("count");

            Product p = new Product(id, productName, type, Productplace, count);
            result.add(p);
            
        }
    }
    }
        catch(Exception e)
        {
           System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
        }

       return result;
    }
    
    public List<Product> leastProductFromCount()
    {
     List<Product> result = new ArrayList<>();
       String sql = "SELECT * FROM products WHERE count < 2 ";
       try(Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery())
        {
        while(rs.next())
        {
            int id = rs.getInt("id");
            String productName =  rs.getString("name");
            String type =  rs.getString("type");
            String place =  rs.getString("place");
            int count =  rs.getInt("count");

            Product p = new Product(id, productName, type, place, count);
            result.add(p);
            
        }
         
    }
        catch(Exception e)
        {
           System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
        }

       return result;
    }
    public boolean  deleteByType(String type, String place)
    {
       
       String sql = "DELETE FROM products WHERE type  = ? AND place = ?";
       try(Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql))
        {
        ps.setString(1, type);
         ps.setString(2, place);
        int rowsDeleted = ps.executeUpdate();
        ps.close();
        con.close();
        return rowsDeleted >0;

       }
       catch(Exception e)
       {
       System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
       }
     return false;
    }

    public boolean updateProduct(String name, int choice, String newValue, int newCount)
    {
        String sql;
        if(choice ==1)
        {
            sql = "UPDATE products SET place = ? WHERE name = ?";
        }
        else if(choice ==2)
        {
            sql = "UPDATE products SET count = ? WHERE name =?";

        }
        else
        {
            return false;
        }
        try(Connection con = DataBaseHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql))
        {
        if (choice ==1)
        {
            ps.setString(1, newValue);
            ps.setString(2, name);
        }
        else{
            ps.setInt(1, newCount);
            ps.setString(2,name);

        }
         int rowUpdated = ps.executeUpdate();
         return rowUpdated>0;

        }
        catch(Exception e)
        {
           System.out.println("Unable to retrive products, Try again later");
         e.printStackTrace();
        }
        return false;

    }
}
