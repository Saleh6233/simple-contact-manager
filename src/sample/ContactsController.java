package sample;

import allData.Person;
import helperClasses.DeleteDuplicate;
import helperClasses.Serializer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import validator.DataValidator;

import javax.swing.*;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

public class ContactsController {

  @FXML
  public ImageView choosenProfileImage;

  @FXML
  public ComboBox<String> genderComboBox;

  @FXML
  private TextField firstNameTextField;

  @FXML
  private TextField lastNameTextField;

  @FXML
  private DatePicker dateOfBirthPicker;

  @FXML
  private TextField heightTextField;

  @FXML
  private TextField weightTextField;

  @FXML
  private Button chooseProfilePhotoButton;

  @FXML
  private Button saveButton;

  @FXML
  private Button clearFormButton;

  @FXML
  private ListView<Person> personListView;

  @FXML
  private Button editSelectedButton;

  @FXML
  private Button viewDetails;

  @FXML
  private Button deleteButton;


  private String profilePhotoPath= null;
  private ArrayList<Person> personsList = null;
  private ObservableList<Person> observablePersonList = null;
  private int indexOfSelectedPersonFromListView= -1;

  private void resetUi(){
    firstNameTextField.setText("");
    lastNameTextField.setText("");
    dateOfBirthPicker.setValue(null);
    heightTextField.setText("");
    weightTextField.setText("");
    genderComboBox.setValue(null);
    this.choosenProfileImage.setImage(null);
  }


  @FXML
  void handleClearFormButtonClicked(ActionEvent event) {
    this.resetUi();
  }

  @FXML
  void handleEditSelectedButtonClicked(ActionEvent event) {

    this.indexOfSelectedPersonFromListView= this.personListView.getSelectionModel().getSelectedIndex();

    if(indexOfSelectedPersonFromListView != -1){
      Person savedPerson = this.personListView.getItems().get(this.indexOfSelectedPersonFromListView);

      String firstName = savedPerson.getFirstName();
      String lastName = savedPerson.getLastName();
      LocalDate dateOfBirth= savedPerson.getDateOfBirth();
      String heightString = savedPerson.getPhoneNumber();
      String weightString= savedPerson.getAddress();
      String gender = savedPerson.getGender();
      this.profilePhotoPath= savedPerson.getPathToPicture();

      this.updateUIWithSavedPersonData(firstName,lastName,dateOfBirth,heightString,weightString,gender);
    }
  }

  private void updateUIWithSavedPersonData(String firstName, String lastName, LocalDate dateOfBirth,
                                           String heightString , String weightString, String gender){
    firstNameTextField.setText(firstName);
    lastNameTextField.setText(lastName);
    dateOfBirthPicker.setValue(dateOfBirth);
    heightTextField.setText(heightString);
    weightTextField.setText(weightString);
    genderComboBox.setValue(gender);
    this.updateProfileImageViewNode();
  }


  @FXML
  void handleViewDetailsButtonClicked(ActionEvent event) {

    this.indexOfSelectedPersonFromListView= this.personListView.getSelectionModel().getSelectedIndex();

    if(indexOfSelectedPersonFromListView != -1) {
      Person person = this.personListView.getItems().get(this.indexOfSelectedPersonFromListView);

      try {
        FXMLLoader fxmlLoader= new FXMLLoader(getClass().getResource("ContactDetailView.fxml"));
        Pane root= (Pane) fxmlLoader.load();

        ContactDetailViewController detailViewController=fxmlLoader.getController();
        detailViewController.transferPersonObject(person);

        Scene detailViewScene= new Scene(root);
        Stage primaryStage= (Stage) this.viewDetails.getScene().getWindow();
        primaryStage.setScene(detailViewScene);
        primaryStage.setTitle("Contact Detail View");
        primaryStage.show();

      }catch (Exception exception){
        JOptionPane.showMessageDialog(null,exception.getMessage());
      }

    }

  }

  @FXML
  void handlesaveButtonButtonClicked(ActionEvent event) {

    String firstName = firstNameTextField.getText();
    String lastName = lastNameTextField.getText();
    LocalDate chooseDate= dateOfBirthPicker.getValue();
    String phoneNumber = heightTextField.getText();
    String address = weightTextField.getText();
    String path = profilePhotoPath;
    String gender= this.genderComboBox.getSelectionModel().getSelectedItem();

    try {
      boolean success = DataValidator.isValidData(firstName,lastName,chooseDate,phoneNumber,address,path,gender);
      Person person = new Person(firstName,lastName,phoneNumber,chooseDate,gender,address,path);


//      if(DeleteDuplicate.exterminateDuplicate(this.personsList,person)) {
//        JOptionPane.showMessageDialog(null, "Duplicate was terminated!");
//      }else {

      if(this.indexOfSelectedPersonFromListView != -1){
        this.personsList.set(indexOfSelectedPersonFromListView,person);
        this.observablePersonList.set(indexOfSelectedPersonFromListView,person);
        boolean binaryFileSavedSuccessful= Serializer.serialize(Serializer.databasePath,this.personsList);
        if(!binaryFileSavedSuccessful) {
          throw new Exception("Could not save to the database file!!");
        }
        this.personListView.refresh();
        this.indexOfSelectedPersonFromListView=-1;
      }else {

          this.personsList.add(person);
          this.observablePersonList.add(person);

          boolean binaryFileSavedSuccessful= Serializer.serialize(Serializer.databasePath,this.personsList);
          if(!binaryFileSavedSuccessful) {
            throw new Exception("Could not save to the database file!!");
          }


      }
      this.personListView.refresh();
      this.resetUi();
    }catch (Exception exception){
      JOptionPane.showMessageDialog(null,exception.getMessage());
    }


  }

  private void updateProfileImageViewNode(){
    Image profileImage= new Image("file://"+ profilePhotoPath);
    this.choosenProfileImage.setImage(profileImage);
  }

  @FXML
  public void handleChooseProfilePhotoButtonClicked(ActionEvent actionEvent) {
    FileChooser fileChooser = new FileChooser();
    Stage primaryStage= (Stage) this.chooseProfilePhotoButton.getScene().getWindow();
    File selectedFile= fileChooser.showOpenDialog(primaryStage);

    if(selectedFile != null){
      String selectedFilePath= selectedFile.toURI().getPath();
      this.profilePhotoPath= selectedFilePath;
      this.updateProfileImageViewNode();

    }

  }

  @FXML
  public void handleLTextViewClicked(MouseEvent mouseEvent) {

  }

  @FXML
  public void initialize(){
    this.personsList = Serializer.deserialize(Serializer.databasePath);

    ArrayList<String> genderOptions= new ArrayList<>();
    genderOptions.add("Male");
    genderOptions.add("Female");
    genderOptions.add("Others");
    ObservableList<String> genderObservableList= FXCollections.observableArrayList(genderOptions);

    this.genderComboBox.setItems(genderObservableList);

    /**
     * Create Dialog Box
     */

    if(this.personsList == null)
      this.personsList = new ArrayList<Person>();

    this.observablePersonList = FXCollections.observableArrayList(personsList);
    this.personListView.setItems(observablePersonList);// basically just showing in the list view

  }

  @FXML
  public void handleDeleteButton(ActionEvent actionEvent) {


    this.indexOfSelectedPersonFromListView= this.personListView.getSelectionModel().getSelectedIndex();

    if(indexOfSelectedPersonFromListView != -1) {
      Person person = this.personListView.getItems().get(this.indexOfSelectedPersonFromListView);
      boolean isDeleted = this.personsList.remove(person);
      observablePersonList.remove(person);
      personListView.getItems().remove(person);
      try {
        boolean binaryFileSavedSuccessful= Serializer.serialize(Serializer.databasePath,this.personsList);
        if(!binaryFileSavedSuccessful)
          throw new Exception("Could not save to the database file!!");
        this.resetUi();

      }catch (Exception e){
        System.err.println(e.getMessage());
      }
      this.indexOfSelectedPersonFromListView=-1;
    }



  }
}
