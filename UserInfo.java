import java.util.HashMap;
import java.io.*;
import java.util.*;
public class UserInfo {
    HashMap<String, String> PassengerList;
    private static final String fileName="userInfo.txt";

    UserInfo(HashMap<String, String> PassengerList) {
        load();
        this.PassengerList = PassengerList;
    }
    private void load() {
        try(BufferedReader br= new BufferedReader(new FileReader(fileName))){
            String line;
            while((line=br.readLine())!=null){
                String[] parts=line.split(":");
                if(parts.length==2){
                    PassengerList.put(parts[0],parts[1]);
                }
            }
        } catch(IOException e){
           System.out.println(e);
        }
    }
    private void save(){
      try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){
          for(Map.Entry<String,String> entry:PassengerList.entrySet()){
              bw.write(entry.getKey()+":"+entry.getValue());
          }
      } catch(IOException e){
          System.out.println(e);
      }
    }

}
