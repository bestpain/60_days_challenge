package collections.q5.hashset;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<Event> eventsList = List.of(new Event("E1", "U1" ,"LOGIN"),
                new Event("E2", "U2" ,"LOGIN"),
                new Event("E3", "U1" ,"PURCHASE"),
        new Event("E1", "U1" ,"LOGIN"),
        new Event("E4", "U3" ,"LOGIN"),
        new Event("E3", "U1" ,"PURCHASE"));

        System.out.println(getDuplicateEvents(eventsList));


    }

    public static List<String> getDuplicateEvents(List<Event> events){
        Set<Event> eventsSet = new HashSet<>();
        List<String> result = new ArrayList<>();

        for(Event event : events){
            if(eventsSet.contains(event)) result.add(event.eventId);
            else eventsSet.add(event);
        }

        return result;
    }
}
