import java.util.Arrays;
import java.time.LocalDate;

public class ResearchProject {
    private final String title;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private Participation[] participants = new Participation[0];

    public ResearchProject(String title, LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Проект заканчивается раньше начала");
        }
        this.startDate = startDate;
        this.endDate = endDate;
        this.title = title;
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getTitle() { return title; }

    private boolean containsParticipant(Researcher researcher) {
        for (Participation participation : participants) {
            if (participation.getResearcher().getId() == researcher.getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean addParticipant(Researcher researcher, int hours) {
        if (researcher == null || hours <= 0) return false;
        if (containsParticipant(researcher)) return false;
        participants = Arrays.copyOf(participants, participants.length + 1);
        participants[participants.length - 1] = new Participation(researcher, hours);
        return true;
    }

    public Participation[] getParticipants() {
        return participants.clone();
    }
}
