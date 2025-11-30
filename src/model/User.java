package model;

public class User {
    private String id;
    private String firstName;
    private String lastName;
    private String birthDate;
    private String address;
    private String documentId;

    public User(String id, String firstName, String lastName, String birthDate, String address, String documentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
        this.documentId = documentId;
    }

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getAddress() {
        return address;
    }

    public String getDocumentId() {
        return documentId;
    }

    @Override
    public String toString() {
        return id + " - " + firstName + " " + lastName + " - " + birthDate + " - " + address + " - " + documentId;
    }

    public String toCSV() {
        return id + ";" + firstName + ";" + lastName + ";" + birthDate + ";" + address + ";" + documentId;
    }
}
