package JavaPractice.Interview.B21thNov26;

import org.testng.annotations.Test;

import java.util.*;
import java.lang.*;

public class OccurranceOfCharacter {
    @Test
    public void Main() {
        String str = "SeleEniIum";
        TreeMap<Character, Integer> map = new TreeMap<Character, Integer>();
        for (int i = 0; i < str.length(); i++) {
            Integer c = map.get(str.charAt(i));
            char ch1 = str.charAt(i);
            if("aeiuoAEOIUO".contains(String.valueOf(ch1))){
//            char ch1 = str.charAt(i);
//            char ch = Character.toLowerCase(ch1);
            //if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
//            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
//                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                if (c == null) {
                    map.put(str.charAt(i), 1);
                } else {
                    map.put(str.charAt(i), ++c);
                }
            }
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "-" + entry.getValue());
        }
    }


}

