package Avaliacao2122.Classes;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EventManager {
    private String name;
    private HashMap<Client, List<Event>> eventMap = new HashMap<>();
    
    public EventManager(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Client addClient(String name, String location){
        Client c = new Client(name, location);
        for (Client existingClient : eventMap.keySet()) {
            if (existingClient.equals(c))
                return existingClient;
        }
        eventMap.put(c, new ArrayList<>());
        return c;
    }

    public Event addEvent(Client c, LocalDate date){
        if (!eventMap.containsKey(c))
            throw new IllegalArgumentException("Cliente não registrado");
        
        List<Event> events = eventMap.get(c);
        
        for (Event e : events) {
            if (e.getDate().equals(date)) {
                throw new IllegalArgumentException("Já existe um evento para este cliente na data especificada");
            }
        }
        
        // Adicionar novo evento
        Event e = new Event(c, date);
        events.add(e);
        return e;
    }

    public String listClients(){
        StringBuilder str = new StringBuilder("Clients:\n");
        for (Client c : eventMap.keySet()) {
            str.append(c).append("\n");
        }
        return str.toString();
    }

    public String listEvents(){
        StringBuilder str = new StringBuilder();
        for (Map.Entry<Client, List<Event>> entry : eventMap.entrySet()) {
            Client client = entry.getKey();
            List<Event> events = entry.getValue();
            str.append(client);
            for (Event e : events) {
                str.append(e).append("\n");
                str.append(e.listActivities());
            }
        }
        return str.toString();
    }


    public List<String> nextEventsByDate() {
        List<Event> allEvents = new ArrayList<>();
    
        for (Map.Entry<Client, List<Event>> entry : eventMap.entrySet()) {
            allEvents.addAll(entry.getValue());
        }
    
        List<String> listString = allEvents.stream()
                .sorted(Comparator.comparing(Event::getDate))
                .map(Event::toString)
                .collect(Collectors.toList());
    
        return listString;
    }

    
    public List<String> clientsWithEvents() {
        ArrayList<String> list = new ArrayList<>();
        for (Client c : eventMap.keySet()){
            if (eventMap.get(c).size() > 0)
                list.add(c.toString());
        }
        return list;
    }

    @Override
    public String toString() {
        return name;
    }
}