package sample;

import allData.Person;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.time.LocalDate;

public class ContactDetailViewController {

  @FXML
  private Label fullNameLabel;

  @FXML
  private Label ageLabel;

  @FXML
  public Label numberLabel;

  @FXML
  public Label addressLabel;

  @FXML
  public Label genderLabel;


  @FXML
  private ImageView profileImageView;

  @FXML
  private Button closeButton;


  private void resetUi(){
    fullNameLabel.setText("");
    ageLabel.setText("");
    numberLabel.setText("");
    addressLabel.setText("");
    genderLabel.setText("");
    this.profileImageView.setImage(null);
  }


  @FXML
  public void handleCloseButtonClicked(ActionEvent actionEvent) {
    this.resetUi();
    switchToBmiTrackerView();
  }

  private void switchToBmiTrackerView(){
    try {
      FXMLLoader fxmlLoader= new FXMLLoader(getClass().getResource("Contacts.fxml"));
      Pane root= (Pane) fxmlLoader.load();
      Scene bmiTrackerViewScene= new Scene(root);
      Stage primaryStage= (Stage) this.closeButton.getScene().getWindow();
      primaryStage.setScene(bmiTrackerViewScene);
      primaryStage.setTitle("Contact Manager App");
      primaryStage.show();

    }catch (Exception e){
      System.err.println(e.getMessage());
    }

  }

  public void transferPersonObject(Person person){

    String firstName ="Name: "+ person.getFirstName()+" "+person.getLastName();
    LocalDate dateOfBirth =person.getDateOfBirth();
    String phoneNumber = "Phone Number: "+person.getPhoneNumber();////////////////////////
    String address ="Address: "+ person.getAddress();
    String gender="Gender: " +person.getGender();
    String pathToProfileImage= "file://"+person.getPathToPicture();

    this.fullNameLabel.setText(firstName);
    this.ageLabel.setText("Birth Date: "+dateOfBirth.toString());
    this.numberLabel.setText(phoneNumber);
    this.addressLabel.setText(address);
    this.genderLabel.setText(gender);
    this.profileImageView.setImage(new Image(pathToProfileImage));


  }
}
