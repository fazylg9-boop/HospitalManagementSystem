public final class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = clean(date);
        this.time = clean(time);
        this.room = clean(room);
    }

    private String clean(String value) {
        return value == null || value.isBlank() ? "Not assigned" : value.strip();
    }

    @Override
    public String toString() {
        return date + " at " + time + ", room: " + room;
    }
}
