public class Main {
    public static void main(String...args) {
        System.out.println("herro");
        int sum = 0;
        for(int i = 0; i < 20; i++) {
            if(i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
