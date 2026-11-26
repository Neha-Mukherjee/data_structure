public class LongestCommonPrefix {
    public static String commonPrefix(String[] str) {
        if (str == null || str.length == 0) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        String first = str[0];
        for (int i = 0; i < first.length();i++){
            char ch = first.charAt(i);
            for (int j = 0;j< str.length;j++){

                if (i >= str[j].length() || str[j].charAt(i) != ch) {
                    return result.toString();
                }
            }
            result.append(ch);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] str = {"flower","flown" , "flop"};
        System.out.println(commonPrefix(str));
    }
}


