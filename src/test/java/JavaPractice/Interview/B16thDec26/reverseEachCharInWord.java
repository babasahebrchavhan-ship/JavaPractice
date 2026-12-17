package JavaPractice.Interview.B16thDec26;

import java.sql.SQLOutput;

public class reverseEachCharInWord {
    public static void main(String[] args){
        String str="My Name is Babasaheb";
        String[] words=str.split(" ");
        String revString="";
        for(int i=0;i<words.length;i++){
          String w=words[i];
            String revWord="";
          for(int j=w.length()-1;j>=0;j--) {

              revWord=revWord+w.charAt(j);
          }
          revString=revString+revWord+" ";
        }
        System.out.println("Reverse String: "+revString);
    }
}
