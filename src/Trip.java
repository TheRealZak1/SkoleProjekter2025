
class Trip {
    //variabler
    private String country;
    private int duration;
    private String date;
    private boolean baggage;

    // Constructor
    public Trip ( String country, int duration,
                  String date, boolean baggage) {
        this.country=country;
        this.baggage=baggage;
        this.date = date; // StartDato
        this.duration = duration;
    }

    // Getters og Setters
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }_

    public String getDate(){
        return date;
    }
    public void setDate(String date){
        this.date = date;
    }


    public int getDuration(){
        return duration;
    }
    public void setDuration(int duration){
        this.duration = duration;
    }

    public boolean getBaggage(){
        return baggage;
    }
    public void setBaggage(boolean baggage){
        this.baggage = baggage;
    }
    // ToString
    @Override
    public String toString() {
        return "Trip to " + country + " for " + duration + " days, starting " + date +
                (baggage ? " with baggage." : " without baggage.");
    }
}