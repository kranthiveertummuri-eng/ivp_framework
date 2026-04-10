package data.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InboxModel {
    private String id;
    @JsonProperty("Name")
    private String name;
    private String created;
    private String inboxName;
}
