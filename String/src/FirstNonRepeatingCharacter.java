import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    public static char firstNonRepeatingChar(String str){
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i=0;i< str.length();i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
           for(int j = 0 ; j<str.length();j++)
            {
                char ch = str.charAt(j);
                if (map.get(ch)!=1)
                    continue;
                else
                    return ch;
            }

        return '\0';
    }

    public static void main(String[] args) {
        String str = "";
        char temp = firstNonRepeatingChar(str);
        if(temp =='\0')
            System.out.println("No non repeating characters");
        else
        System.out.println(firstNonRepeatingChar(str));
    }
}
