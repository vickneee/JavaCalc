public class Main {

    public static void main(String[] args) {

        Cal cal = new Cal();

        System.out.println(cal.addMe(2, 5));
        System.out.println(Cal.subMe(2, 5)); // Static method
        System.out.println(cal.mulMe(2, 5));
        System.out.println(cal.divMe(2, 5));
    }
}
