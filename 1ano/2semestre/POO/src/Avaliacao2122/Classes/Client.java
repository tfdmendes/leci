package Avaliacao2122.Classes;

public class Client {
    private String name, location;

    public Client(String name, String location){
        this.name = name; 
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return name + "[" + location + "]";
    }

    public boolean equals(Client otherClient){
        return this.name.equals(otherClient.getName()) && this.location.equals(otherClient.getLocation());
    }

}
