package tcpobject;

import java.io.Serializable;

// Serializable allows this object to be sent through an ObjectOutputStream.
// A message object that can be converted to bytes and sent across the network.
public class Data implements Serializable {
    // The unique number assigned to this message by the sender.
    private int id;

    // The text entered by the user.
    private String value;

    // Empty constructor is available for Java object deserialization.
    Data() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
