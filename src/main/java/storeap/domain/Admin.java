package storeap.domain;

import java.util.List;

public class Admin extends Person{
    private String rol;
    private String permissions;

    // contructores
    public Admin(int id, String name, String lastName, String email, String password, boolean status, String permissions, String rol) {
        super(id, name, lastName, email, password, status);
        this.permissions = permissions;
        this.rol = rol;
    }

    public Admin() {
    }

    public Admin(String email) {
        super(email);
    }

    //getter and setter
    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getPermissions() {
        return permissions;
    }

    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }

    // metodos propios

    public Person createUser(Person person){
        return person;
    }

    @Override
    public Person updatePerson(Person person) {
        return super.updatePerson(person);
    }

    @Override
    public List<Person> getAllPerson() {
        return super.getAllPerson();
    }

    @Override
    public Person getPersonById(int id) {
        return super.getPersonById(id);
    }

    @Override
    public void deletePerson(int id) {
        super.deletePerson(id);
    }
}




