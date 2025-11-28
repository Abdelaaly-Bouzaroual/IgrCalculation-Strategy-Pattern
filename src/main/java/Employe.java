import java.util.Scanner;

public class Employe{
    public static void main(String[] args) {

        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        boolean valid = false;
        while (!valid) {

            System.out.println("Enter the your country");
            String country = scanner.nextLine().toLowerCase();
            if (country.equals("maroc")) {
                context.setIgrStratery(new IgrMaroc());
                valid = true;
            } else if (country.equals("algery")) {
                context.setIgrStratery(new IgrAlgery());
                valid = true;
            } else if (country.equals("tunesie")) {
                context.setIgrStratery(new IgrTunesie());
                valid = true;
            } else {
                System.out.println("Invalid country");
            };
        }

        System.out.println("Enter your salary");
        double salary = scanner.nextInt();
        context.executeIgrStratery(salary);

        System.out.println("Your Salary after implementing the IGR is " + salary);
    }
}
