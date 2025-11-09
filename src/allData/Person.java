package allData;

import java.io.Serializable;
import java.time.LocalDate;

public class Person implements Serializable,Comparable<Person> {

  private String firstName;
  private String lastName;
  private String phoneNumber;
  private LocalDate dateOfBirth;
  private String gender;
  private String address;
  private String pathToPicture;


  public Person(String firstName, String lastName, String phoneNumber, LocalDate dateOfBirth,
                String gender, String address, String pathToPicture) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.phoneNumber = phoneNumber;
    this.dateOfBirth = dateOfBirth;
    this.gender = gender;
    this.address = address;
    this.pathToPicture = pathToPicture;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public String getPathToPicture() {
    return pathToPicture;
  }

  public void setPathToPicture(String pathToPicture) {
    this.pathToPicture = pathToPicture;
  }



  @Override
  public String toString() {
    return "First Name= " + firstName  +
      " Last Name= " + lastName +
      " Phone Number= " + phoneNumber +
      " Date Of Birth= " + dateOfBirth +
      " Gender= " + gender  +
      " Address= " + address ;
  }

  @Override
  public int compareTo(Person o) {
    System.out.println("Compare to was called!");
    return this.phoneNumber.compareTo(o.getPhoneNumber());
  }
}
