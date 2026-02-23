public class Main {

    public static void main(String[] args) {

        Authentication auth = new Authentication();

        boolean success = auth.authenticate();

        if (!success) {
            System.out.println("Access denied.");
            return;
        }

        System.out.println("System starting...");
    }
}