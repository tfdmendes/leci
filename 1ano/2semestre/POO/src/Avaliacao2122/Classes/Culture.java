package Avaliacao2122.Classes;

import utils.Formatting;


public class Culture extends Activity {

    public enum Option{
        ARCHITECTURAL_TOUR, RIVER_TOUR, ART_MUSEUM, WINE_TASTING
    }

    public Culture(Option o , int numberParticipants){
        super(numberParticipants, 22, o);

    }

    @Override
    public String toString() {
        return Formatting.capitalize(getModality().toString().replace("_", " ").toLowerCase()) + " with " + getNumberParticipants() + " participants.";
    }

}