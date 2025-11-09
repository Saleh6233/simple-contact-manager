package helperClasses;

import allData.Person;

import java.util.ArrayList;

public class DeleteDuplicate {

  public static boolean exterminateDuplicate(ArrayList<Person> personArrayList, Person person){
    int found= 1,j=0;
    for (int i=0;i< personArrayList.size();i++){
       found= personArrayList.get(i).compareTo(person);
       if(found==0) {
         j=i;
       }
      if(found==0) {
        personArrayList.remove(j);
        return true;
      }

    }
    return false;
  }

}
