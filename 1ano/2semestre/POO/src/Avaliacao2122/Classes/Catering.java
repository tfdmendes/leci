package Avaliacao2122.Classes;

import utils.Formatting;

public class Catering extends Activity {

    public enum Option{
        FULL_MENU, DRINKS_AND_SNACKS, LIGHT_BITES
    }

    public Catering(Option o, int numberParticipants){
        super(numberParticipants, 25, o);

    }

    @Override
    public String toString() {
        return "'" + Formatting.capitalize(getModality().toString().replace("_", " ").toLowerCase()) + "' for " + getNumberParticipants() + " participants.";
    }
    
}
