import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes = new ArrayList<>();
    private List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(String id, String name, String email,
                             String fieldOfStudy, Institute institute) {
        super(id, name, email);
        if (fieldOfStudy.isBlank()) {
            throw new IllegalArgumentException("Укажите область исследований.");
        }
        this.fieldOfStudy = fieldOfStudy;
        addInstitute(institute);
    }

    public void addInstitute(Institute institute) {
        Objects.requireNonNull(institute);
        if (!institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public Participation participate(Project project, int hours) {
        for (Participation participation : participations) {
            if (participation.getProject() == project) {
                throw new IllegalArgumentException("Сотрудник уже участвует в этом проекте.");
            }
        }
        Participation participation = new Participation(project, hours);
        participations.add(participation);
        return participation;
    }

    @Override
    public String toString() {
        return super.toString() + " | исследования: " + fieldOfStudy
                + " | кафедры: " + institutes + " | проекты: " + participations;
    }
}
