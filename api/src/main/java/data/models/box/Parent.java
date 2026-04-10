package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Parent {
    private String type;
    private String id;
    @JsonProperty("sequence_id")
    private String sequenceId;
    private String etag;
    private String name;
}
