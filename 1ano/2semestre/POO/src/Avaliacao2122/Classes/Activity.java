package Avaliacao2122.Classes;

public  abstract class Activity {

    private int numberParticipants;
    private int pricePerParticipant;
    private Enum<?> modality;


    public Activity(int numberParticipants, int pricePerParticipant, Enum<?> modality){
        this.numberParticipants = numberParticipants;
        this.pricePerParticipant = pricePerParticipant;
        this.modality = modality;
    }

    public int getNumberParticipants() {
        return numberParticipants;
    }

    public void setNumberParticipants(int numberParticipants) {
        this.numberParticipants = numberParticipants;
    }

    public int getPricePerParticipant() {
        return pricePerParticipant;
    }

    public void setPricePerParticipant(int pricePerParticipant) {
        this.pricePerParticipant = pricePerParticipant;
    }

    public Enum<?> getModality() {
        return modality;
    }

    public void setModality(Enum<?> modality) {
        this.modality = modality;
    }

    @Override
    public abstract String toString();
}