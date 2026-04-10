package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MetadataInfo {
    @JsonProperty("ivp_source_channel")
    private String ivpSourceChannel;
    @JsonProperty("ivp_redacted")
    private String ivpRedacted;
    @JsonProperty("$id")
    private String id;
    @JsonProperty("$version")
    private int version;
    @JsonProperty("$type")
    private String type;
    @JsonProperty("$parent")
    private String parent;
    @JsonProperty("$typeVersion")
    private int typeVersion;
    @JsonProperty("$template")
    private String template;
    @JsonProperty("$scope")
    private String scope;
    @JsonProperty("$canEdit")
    private boolean canEdit;
}
