

import java.time.LocalDate;

public class BankApplicationGS {

    // Fields
    String name;
    long AccountNumber;
    String PanNumber;
    LocalDate DOB;
    long PhoneNumber;
    String Email;
    String Address;

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        AccountNumber = accountNumber;
    }

    public String getPanNumber() {
        return PanNumber;
    }

    public void setPanNumber(String panNumber) {
        PanNumber = panNumber;
    }

    public LocalDate getDOB() {
        return DOB;
    }

    public void setDOB(LocalDate dOB) {
        DOB = dOB;
    }

    public long getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    // Main method
    public static void main(String[] args) {

        BankApplicationGS B = new BankApplicationGS();

        B.setAccountNumber(8767787878778L);
        B.setAddress("Khammam");
        B.setDOB(LocalDate.of(1998, 9, 12));
        B.setEmail("samala@gmail.com");
        B.setName("Lokesh");
        B.setPanNumber("EWS8578JNN");
        B.setPhoneNumber(8764837373L);

        System.out.println(B.getName());
        System.out.println(B.getDOB());
        System.out.println(B.getAccountNumber());
        System.out.println(B.getPhoneNumber());
        System.out.println(B.getEmail());
        System.out.println(B.getPanNumber());
        System.out.println(B.getAddress());
    }
}
