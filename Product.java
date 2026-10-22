// Represents the product data model

public class Product {

    //Encapsulation (data hiding)
    private int id;
    private String name;
    private String type;
    private String place;
    private int count;

    //Initializes object values
    public Product(int id, String name, String type, String place, int count) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.place = place;
        this.count = count;
    }

    //Used to access and modify private data
    public void setId(int id)
    {
        this.id =id;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getId()
    {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getPlace() {
        return place;
    }

    public int getCount() {
        return count;
    }

    @Override
    // Converts object to readable format when printing

    public String toString() {
        return "Product [id = "+ id +" name=" + name + ", type=" + type + ", place=" + place + ", count=" + count + "]";
    }
}
