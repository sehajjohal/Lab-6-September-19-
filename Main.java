public class Main {
    public static void main(String[] args) {
        String sentence = "Beavers build clever dams in cold rivers";
        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char c = Character.toLowerCase(sentence.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }

        System.out.println("The number of vowels in the above sentence are: " + count);
    }
}
