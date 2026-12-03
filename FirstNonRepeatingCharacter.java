// import java.util.Arrays;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {

  public static int firstUniqChar(String s) {
    HashMap<String,Integer> charsHashMap=new HashMap<>();
    String[] chars = s.toLowerCase().split("");

    for (int i=0;i<chars.length;i++) {
      String c=chars[i];
      if(charsHashMap.containsKey(c)){
        charsHashMap.put(c, -1);
      }
      else{
        charsHashMap.put(c, i); 
      }
    }


    String key = charsHashMap.entrySet()
      .stream()
      .filter(entry -> entry.getValue() != -1)
      .sorted(Map.Entry.comparingByValue())
      .map(Map.Entry::getKey)
      .findFirst()
      .orElse("default");


    return s.toLowerCase().indexOf(key);
  }

  public static void main(String[] args) {
    System.out.println(firstUniqChar("leetcode"));

    System.out.println(firstUniqChar("loveleetcode"));

  }
}
