public class ExamAssessment extends Assessment {
    private String venue;
    private int seatNumber;

    public ExamAssessment() {
        super();
        this.venue ="";
        this.seatNumber = 0;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        if(venue == null || venue.trim().isEmpty()) {
            throw new InvalidGradeException("Venue cannot be empty.");
        }

        this.venue = venue.trim().toUpperCase();
    }

    public int getSeats() {
        return seatNumber;
    }

    public void setSeats(int seats) {
        if(seats <= 0) {
            throw new InvalidGradeException("Seats cannot be less than 1.");
        }

        this.seatNumber = seats;
    }

    @Override
    public String toString(){
        return "Venue: " + venue + " | " + "Seats: " + seatNumber;
    }
}
