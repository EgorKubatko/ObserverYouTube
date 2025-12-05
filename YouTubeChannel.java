import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject {

    private final List<Observer> subscribers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer sub : subscribers) {
            sub.update(message);
        }
    }

    public void uploadVideo(String title) {
        System.out.println("Канал завантажив нове відео: " + title);
        notifyObservers("Нове відео: " + title);
    }
}
