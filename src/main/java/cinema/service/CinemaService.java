package cinema.service;

import cinema.model.Screening;
import cinema.model.Viewer;
import java.util.ArrayList;
import java.util.List;

public class CinemaService {
    private List<Screening> screenings = new ArrayList<>();

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void showSchedule() {
        System.out.println("=== Расписание сеансов ===");
        for (int i = 0; i < screenings.size(); i++) {
            System.out.println((i + 1) + ". " + screenings.get(i));
        }
    }

    public boolean buyTicket(Viewer viewer, Screening screening) {
        int ageLimit = screening.getMovie().getAgeLimit();
        if (viewer.getAge() < ageLimit) {
            System.out.println("Отказ: зрителю " + viewer.getName() + " (" + viewer.getAge()
                    + " лет) нельзя на фильм \"" + screening.getMovie().getTitle() + "\" (" + ageLimit + "+).");
            return false;
        }
        System.out.println("Билет продан: " + viewer.getName() + " -> " + screening);
        return true;
    }
}