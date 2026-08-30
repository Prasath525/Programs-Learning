package String;

import java.util.LinkedHashSet;

public class RemoveDuplicates {
	
	public static void main(String[] args) {

        String str = "programming";

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(char ch : str.toCharArray()){
            set.add(ch);
        }

        StringBuilder result = new StringBuilder();
        for(char ch : set){
            result.append(ch);
        }

        System.out.println(result);
    }
}

//public class RemoveDuplicates {
//    public static void main(String[] args) {
//
//        String str = "programming";
//        String result = "";
//
//        for(int i=0; i<str.length(); i++){
//            char ch = str.charAt(i);
//
//            if(result.indexOf(ch) == -1){
//                result += ch;
//            }
//        }
//
//        System.out.println(result);
//    }
//}

