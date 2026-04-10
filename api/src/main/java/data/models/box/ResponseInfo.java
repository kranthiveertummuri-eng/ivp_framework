package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ResponseInfo {
    @JsonProperty("attachment_1")
    private Attachment attachment1;
    @JsonProperty("attachment_2")
    private String attachment2;
    @JsonProperty("attachment_3")
    private String attachment3;
    @JsonProperty("attachment_4")
    private String attachment4;
    @JsonProperty("attachment_5")
    private String attachment5;
}
