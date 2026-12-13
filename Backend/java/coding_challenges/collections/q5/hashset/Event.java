package collections.q5.hashset;

public class Event {
    String eventId;
    String userId;
    String type;

    public Event( String eventId,
    String userId,
    String type){
        this.eventId =  eventId;
        this.userId = userId;
        this.type = type;
    }

    @Override
    public int hashCode(){
        return Integer.parseInt(this.eventId.substring(1));
    }

    @Override
    public boolean equals(Object other){

        if(other instanceof Event otherEvent){
            if(!this.type.equals(otherEvent.type)) return false;
            if(!this.userId.equals(otherEvent.userId)) return false;
            if(!this.eventId.equals(otherEvent.eventId)) return false;

            return true;
        }

        return false;
    }



    @Override
    public String toString() {
        return "Event{" +
                "eventId='" + eventId + '\'' +
                ", userId='" + userId + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
