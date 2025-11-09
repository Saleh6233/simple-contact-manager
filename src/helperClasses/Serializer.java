package helperClasses;

import allData.Person;

import java.io.*;
import java.util.ArrayList;

public class Serializer {

  public static final String databasePath="D:\\Project\\Simple Contact Manager\\src\\database.bin";


  public static boolean serialize(String filePath, ArrayList<Person> personArrayList){
    File databaseFile= new File(filePath);
    FileOutputStream fileOutputStream = null;
    ObjectOutputStream objectOutputStream= null;

    boolean success= false;

    try {
      fileOutputStream = new FileOutputStream(databaseFile);
      objectOutputStream= new ObjectOutputStream(fileOutputStream);
      objectOutputStream.writeObject(personArrayList);
      success = true;
    }catch (Exception exception){
      success =false;
    }

    return success;

  }


  public static ArrayList<Person> deserialize(String filePath){
    File databaseFile= new File(filePath);
    FileInputStream fileInputStream = null;
    ObjectInputStream  objectInputStream= null;

    ArrayList<Person> list = null;

    try {
      fileInputStream = new FileInputStream(filePath);
      objectInputStream = new ObjectInputStream(fileInputStream);

      list=(ArrayList<Person>) objectInputStream.readObject();
    }catch (Exception exception){
      System.err.println(exception.toString());
    }
    return list;
  }

}
