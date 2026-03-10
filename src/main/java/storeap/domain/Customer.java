package storeap.domain;

import java.util.List;

public class Customer extends Person{

    private double quote;
    private String customerType;

    //contructores
    public Customer(int id, String name, String lastName, String email, String password, boolean status, double quote, String customerType) {
        super(id, name, lastName, email, password, status);
        this.quote = quote;
        this.customerType = customerType;
    }

    public Customer(){
        super();
    }


    public Customer(String email) {
        super(email);
    }

    //getter and setter
    public double getQuote() {
        return quote;
    }

    public void setQuote(double quote) {
        this.quote = quote;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    // metodos propios
    @Override
    public <T> void createUser(T person) {

        Customer customer = new Customer();

        System.out.println("Ingrese el id del huesped");
        int id = scanner.nextInt();
        scanner.nextLine();
        customer.id = id;

        System.out.println("Ingrese el nombre del huesped");
        String name = scanner.nextLine();
        customer.name = name;

        System.out.println("Ingrese el apellido del huesped");
        String lastname = scanner.nextLine();
        customer.lastName = lastname;

        System.out.println("Ingrese el email del huesped");
        String email = scanner.nextLine();
        customer.email = email;

        System.out.println("Ingrese el password del huesped");
        String password = scanner.nextLine();
        customer.password = password;

        System.out.println("Ingrese el estado del cliente");
        boolean state = scanner.nextBoolean();
        customer.status = state;

        System.out.println("Cupo");
        double quote = scanner.nextDouble();
        customer.quote = quote;

        System.out.println("Tipo de cliente");
        String customerType = scanner.nextLine();
        customer.customerType = customerType;
    }

    @Override
    public List<Person> getAllPerson() {
        return super.getAllPerson();
    }

    @Override
    public Person updatePerson(Person person) {
        return super.updatePerson(person);
    }

//    @Override
//    public Person getPersonById(int id,Customer customer) {
//        return super.getPersonById(id);
//    }

    @Override
    public void deletePerson(int id) {
        super.deletePerson(id);
    }
}
