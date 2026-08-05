package String;
public class FirstUniqueChar {
    public static void main(String[] args) {
        String s = "shashank";

        int result = firstUniqChar(s);

        if(result == -1){
            System.out.println("No unique character");
        } else {
            System.out.println("First unique character index: " + result);
            System.out.println("Character: " + s.charAt(result));
        }
    }


    static int firstUniqChar(String s) {
        int[] freq = new int[256];


        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i)]++;
        }
        for(int i = 0; i < s.length(); i++){
            if(freq[s.charAt(i)] == 1){
                return i;
            }
        }

        return -1;
    }
}