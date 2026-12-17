package JavaPractice.Interview.B16thDec26;

import java.util.TreeSet;

public class remvDupCharSet {
    public static void main(String[] args) {
        String str = "Babasaheb";
        TreeSet<Character> set=new TreeSet<>();
        StringBuffer sb=new StringBuffer();
        StringBuffer sb1=new StringBuffer();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if(!set.contains(c)){
                set.add(c);
                sb.append(c);
            }
            else {
                sb1.append(c);
            }
        }
        System.out.println("Non-dup String: "+sb.toString());
        System.out.println("Duplicate Character: "+sb1.toString());
    }
}
