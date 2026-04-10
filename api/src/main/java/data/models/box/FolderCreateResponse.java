package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class FolderCreateResponse {
    @JsonProperty("folder-create")
    private FolderCreate folderCreate;
}
