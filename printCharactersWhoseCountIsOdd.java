import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
public class printCharactersWhoseCountIsOdd {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.err.print("Enter the String: ");
        String s=jk.next();
        System.out.print("The odd characters are: "+characters(s));
    }
    private static String characters(String s){
        Map<Character,Integer>map=new LinkedHashMap<>();
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch:map.keySet()){
            if(map.get(ch)%2!=0){
               sb.append(ch);
            }
        }
        return sb.toString();

    }
}
