class MovieTheater {

    public double getTicketPrice(int age) {

        if (age < 5) {
            return 0.0;
        } 
        else if (age >= 5 && age <= 12) {
            return 5.0;
        } 
        else if (age >= 13 && age <= 60) {
            return 10.0;
        } 
        else {
            return 5.0; // 50% discount for senior citizens
        }
    }
    public static void main(String[] args) {
        MovieTheater mt = new MovieTheater();
        System.out.println("Ticket Price = $" + mt.getTicketPrice(65));
    }
}
