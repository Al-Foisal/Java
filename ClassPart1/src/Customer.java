public class Customer {
    private String name;
    private int creditLimit;
    private String email;

    public Customer(){
        this("Demo name",1000,"Demo email");
        System.out.println("Empty constructor call.");
    }

    public Customer(String name, int creditLimit, String email) {
        System.out.println("Main constructor call.");
        this.name = name;
        this.creditLimit = creditLimit;
        this.email = email;
    }

    public Customer(String name, String email) {
        this(name,1000,email);
        System.out.println("Overloaded constructor call.");
    }
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getCreditLimit() {
        return creditLimit;
    }
}
