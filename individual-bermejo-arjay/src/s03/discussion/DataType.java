package s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'V';
        byte num = 100;
        short num2 =200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.56789F;
        double price2 = 69.4958764957694;
        String firstName = "Arjay";
        String lastName = "Bermejo";

        // Expected Output: Bermejo, Arjay B.
        System.out.println(lastName + ", " + firstName + " " + middleInitial + '.');



    }
}
