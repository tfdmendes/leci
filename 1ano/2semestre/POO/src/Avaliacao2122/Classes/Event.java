package Avaliacao2122.Classes;

import java.time.LocalDate;
import java.util.HashSet;

import Avaliacao2122.IEvent;

public class Event implements IEvent {

    private Client c;
    private LocalDate date;
    private int totalPrice = 0;

    private HashSet<Activity> activitiesSet = new HashSet<>();
    private HashSet<Enum<?>> sportModalities = new HashSet<>();
    private HashSet<Enum<?>> cultureModalities = new HashSet<>();
    private boolean hasCatering = false;

    public Event(Client c, LocalDate date){
        this.c = c;
        this.date = date;
    }

    public Client getClient() {
        return c;
    }


    public void setC(Client c) {
        this.c = c;
    }


    public void setDate(LocalDate date) {
        this.date = date;
    }


    @Override
    public Event addActivity(Activity activity) {
        if (activitiesSet == null)
            return null;

        if(activity instanceof Catering){
            if (hasCatering)
                throw new IllegalArgumentException("Cannot have more than 1 catering activity");
            hasCatering = true;
        }else if (activity instanceof Sport){
            if(sportModalities.contains(activity.getModality()))
                throw new IllegalArgumentException("Cannot add duplicate Sport modality to the event");
            sportModalities.add(activity.getModality());
        }else if(activity instanceof Culture){
            if(cultureModalities.contains(activity.getModality()))
                throw new IllegalArgumentException("Cannot add duplicate Culture modality to the event");
            cultureModalities.add(activity.getModality());
        } 
        activitiesSet.add(activity);
        return this; 
    }

    @Override
    public LocalDate getDate() {
        return date;
    }

    @Override
    public double totalPrice() {
        for(Activity a : activitiesSet){
            totalPrice += a.getPricePerParticipant() * a.getNumberParticipants();
        }
        return totalPrice;
    }

    public String listActivities(){
        String str = "";
        for(Activity a : activitiesSet){
            str +=  "             " + a + "\n";
        }
        return str += "\n";
    }


    @Override
    public String toString() {
        return "\n*** Evento em: " + date + ", total=" + totalPrice() + " euros";
    }
}
