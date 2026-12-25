class Theator {

    void bookTickets(Integer count) {
        System.out.println("Booked " + count + " tickets.");
    }

    void bookTickets(Integer count, String seatType) {
        System.out.println("Booked " + count + " " + seatType + " tickets.");
    }

    void bookTickets(Integer count, String seatType, String discount) {
        System.out.println("Booked " + count + " " + seatType
                + " tickets with " + discount + " discount.");
    }
}

public class MethodOverLoading {

    public static void main(String[] args) {

        Theator t1 = new Theator();

        // Compile-time method overloading
        t1.bookTickets(5);
        t1.bookTickets(5, "VIP");
        t1.bookTickets(5, "VIP", "dic20");
    }
}