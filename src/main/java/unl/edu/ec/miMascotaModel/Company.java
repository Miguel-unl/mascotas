package unl.edu.ec.miMascotaModel;

public class Company extends BaseEntity {
    private String name;
    private String ruc;
    private String address;
    private String phone;

    public Company() {}

    // Getters y Setters...
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
