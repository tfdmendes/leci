package Avaliacao2122.Classes;

import utils.Formatting;

public class Sport extends Activity {

    public enum Modality{
        KAYAK, HIKING, BIKE, BOWLING
    }

    public Sport(Modality m, int numberParticipants){
        super(numberParticipants, 30, m);

    }
    @Override
    public String toString() {
        return Formatting.capitalize(getModality().toString().toLowerCase()) + " sporting activity with " + getNumberParticipants() + " participants.";
    }

}
