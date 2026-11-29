package JavaPractice.Interview.B21thNov26;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.TreeMap;

public class countf1 {
    @Test(invocationCount = 100,groups = "regression")
    public  void Main(){

      String str="My name is Babasaheb";
        TreeMap<Character,Integer> map=new TreeMap<>();
        for(int i=0;i<str.length();i++) {
            Integer c=map.get(str.charAt(i));
            if(c==null){
                map.put(str.charAt(i),1);
            }
            else{
                map.put(str.charAt(i),++c);
            }
        }
        for(Map.Entry<Character,Integer>entry:map.entrySet()){
            System.out.println(entry.getKey()+"-"+entry.getValue());
        }
    }
}
