public class BeachTrip extends Trip {
    private boolean allInclusive;
    private boolean hasHotelPool;

    public BeachTrip(String country, int duration, String startDate, boolean baggage,
                     boolean allInclusive, boolean hasHotelPool) {
        super(country, duration, startDate, baggage);
        this.allInclusive = allInclusive;
        this.hasHotelPool = hasHotelPool;
    }

    public boolean isAllInclusive() {
        return allInclusive;
    }

    public void setAllInclusive(boolean allInclusive) {
        this.allInclusive = allInclusive;
    }

    public boolean hasHotelPool() {
        return hasHotelPool;
    }

    public void setHasHotelPool(boolean hasHotelPool) {
        this.hasHotelPool = hasHotelPool;
    }

    @Override
    public String toString() {
        return super.toString() +
                " Beach trip details: " +
                (allInclusive ? "all-inclusive, " : "not all-inclusive, ") +
                (hasHotelPool ? "hotel has pool." : "no pool at hotel.");
    }
}
