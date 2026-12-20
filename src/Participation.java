public class Participation {
    private final Researcher researcher;
    private final int hours;

    public Participation(Researcher researcher, int hours) {
        if (researcher == null || hours <= 0) {
            throw new IllegalArgumentException("Некорректное участие");
        }
        this.researcher = researcher;
        this.hours = hours;
    }

    public Researcher getResearcher() { return researcher; }
    public int getHours() { return hours; }
}
