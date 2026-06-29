package Avaliacao2122;

import java.time.LocalDate;

import Avaliacao2122.Classes.Activity;
import Avaliacao2122.Classes.Event;

public interface IEvent {
    Event addActivity(Activity activity);
    LocalDate getDate();
    double totalPrice();
}

