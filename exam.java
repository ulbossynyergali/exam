import java.util.ArrayList;
import java.util.List;

interface MarketEvent {
    String getDescription();
}

class PriceChangeEvent implements MarketEvent {
    private String symbol;
    private double price;

    public PriceChangeEvent(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return "Изменение цены [" + symbol + "]: " + price;
    }
}

class ThresholdEvent implements MarketEvent {
    private String message;

    public ThresholdEvent(String message) {
        this.message = message;
    }

    @Override
    public String getDescription() {
        return "Достигнут порог: " + message;
    }
}

interface NotificationChannel {
    void send(String message);
}

class EmailNotification implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("[Уведомление по Email]: " + message);
    }
}

interface Observer {
    void update(MarketEvent event);
}

class PrivateInvestor implements Observer {
    private String name;
    private NotificationChannel channel;

    public PrivateInvestor(String name, NotificationChannel channel) {
        this.name = name;
        this.channel = channel;
    }

    @Override
    public void update(MarketEvent event) {
        if (event instanceof PriceChangeEvent || event instanceof ThresholdEvent) {
            channel.send(name + ", получено событие: " + event.getDescription());
        }
    }
}

class Stock {
    private String symbol;
    private List<Observer> observers = new ArrayList<>();

    public Stock(String symbol) {
        this.symbol = symbol;
    }

    public void attach(Observer o) {
        observers.add(o);
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers(MarketEvent e) {
        for (Observer o : observers) {
            o.update(e);
        }
    }
}

public class exam {
    public static void main(String[] args) {
        Stock apple = new Stock("AAPL");
        NotificationChannel email = new EmailNotification();
        Observer ulbossyn = new PrivateInvestor("Ергали Улбосын", email);

        apple.attach(ulbossyn);

        System.out.println("Система управления торгами запущена");

        apple.notifyObservers(new PriceChangeEvent("AAPL", 175.50));
        apple.notifyObservers(new ThresholdEvent("Цена достигла уровня продажи (180.0)!"));
    }
}