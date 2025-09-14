public class SkiTrip extends Trip {
    private boolean skiPassIncluded;
    private int numberOfSlopes;

    public SkiTrip(String country, int duration, String startDate, boolean baggage,
                   boolean skiPassIncluded, int numberOfSlopes) {
        super(country, duration, startDate, baggage);
        this.skiPassIncluded = skiPassIncluded;
        this.numberOfSlopes = numberOfSlopes;
    }

    public boolean isSkiPassIncluded() {
        return skiPassIncluded;
    }

    public void setSkiPassIncluded(boolean skiPassIncluded) {
        this.skiPassIncluded = skiPassIncluded;
    }

    public int getNumberOfSlopes() {
        return numberOfSlopes;
    }

    public void setNumberOfSlopes(int numberOfSlopes) {
        this.numberOfSlopes = numberOfSlopes;
    }

    @Override
    public String toString() {
        return super.toString() +
                " Ski trip details: " +
                (skiPassIncluded ? "skipass included, " : "no skipass, ") +
                numberOfSlopes + " slopes.";
    }
}
