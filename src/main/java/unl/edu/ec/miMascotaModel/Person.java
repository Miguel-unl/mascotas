package unl.edu.ec.miMascotaModel;

public abstract class Person extends BaseEntity {
    private String firstName;
    private String lastName;
    private String identification; // Cédula/DNI
    private String phone;
    private String email;

    public Person() {}

    public Person(String firstName, String lastName, String identification, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.identification = identification;
        this.phone = phone;
        this.email = email;
    }

    // Getters y Setters OBLIGATORIOS para todos los campos
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getIdentification() { return identification; }
    public void setIdentification(String identification) { this.identification = identification; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return firstName + " " + lastName; }
}