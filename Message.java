import  java.io.Serializable;
import java.util.Map;

//data sent between the routers
public class Message implements Serializable {
    //which router sent it
    public String senderId;
    //distance vector
    public Map<String, Integer> distanceVector;

    public Message(String senderId,Map<String, Integer> distanceVector) {
        this.senderId = senderId;
        this.distanceVector = distanceVector;
    }
}
