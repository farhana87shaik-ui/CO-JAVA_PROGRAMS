class BookTheaterSeats {
    int total_seats = 10;

    void bookSeats(int seats) {
        if (total_seats >= seats) {
            System.out.println(seats + " seats booked successfully");
            total_seats = total_seats - seats;
            System.out.println("Seats left: " + total_seats);
        } else {
            System.out.println("Sorry, seats cannot be booked");
            System.out.println("Seats left: " + total_seats);
        }
    }
}

class Main extends Thread {
    static BookTheaterSeats b;
    int seats;

    public void run() {
        b.bookSeats(seats);
    }

    public static void main(String[] args) {
        b = new BookTheaterSeats();

        Main a1 = new Main();
        a1.seats = 7;
        a1.start();
        Main a2 =new Main();
        a2.seats=6;
        a2.start();

    }
}
