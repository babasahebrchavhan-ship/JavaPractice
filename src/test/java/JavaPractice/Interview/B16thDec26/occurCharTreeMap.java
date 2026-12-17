package JavaPractice.Interview.B16thDec26;

import java.util.Map;
import java.util.TreeMap;

public class occurCharTreeMap {
    public static void main(String[] args){
        String str="Babasaheb";
        TreeMap<Character,Integer> map=new TreeMap<>();
        for(int i=0;i<str.length();i++){
            Integer c=map.get(str.charAt(i));
            if(c==null){
                map.put(str.charAt(i),1);
            }
            else{
                map.put(str.charAt(i),++c);
            }
        }
        for(Map.Entry entry:map.entrySet()){
            System.out.println(entry.getKey()+"-"+entry.getValue());
        }
    }
}
