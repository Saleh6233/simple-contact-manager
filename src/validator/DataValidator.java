package validator;

import allException.InvalidData;
import allException.InvalidNameException;
import allException.NullException;

import java.time.LocalDate;

public class DataValidator {

  private static final int LENGTH=3;

  public static boolean isValidData(String first, String last, LocalDate date, String phoneNumber,
                                    String address, String path, String gender) throws Exception{
    if(!isNameNotNull(first))
      throw new InvalidNameException(first+" is not valid. First name must have 3 characters!");
    if(!isNameNotNull(last))
      throw new InvalidNameException(last+" is not valid. Last name must have 3 characters!");
    if (isNull(date))
      throw new NullException("Date must be choosen correctly! ");

    if(!isNotNullOrNotSufficient(phoneNumber))
      throw new InvalidData(phoneNumber+" number is not valid! Try again! or increase length!");

    if(!isNotNullOrNotSufficient(address))
      throw new InvalidData(address+" address is not valid! Try again! or increase length!");

    if (isNull(path))
      throw new NullException("Invalid path to profile picture. Select your photo correctly!");
    if(isNull(gender))
      throw new NullException("Choose gender correctly!");

    return true;
  }

  public static <T> boolean isNull(T data ){
    return data == null;
  }

  public static boolean isNameNotNull(String value){
    return !isNull(value) && value.length() >= 3;
  }

  public static boolean isNotNullOrNotSufficient(String value){
    if( (value!= null) && value.length()>=3 )
      return true;
    else
      return false;

    //return !isNull(value) && value.length() >= 3;
  }



}
