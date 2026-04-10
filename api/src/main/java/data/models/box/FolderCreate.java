package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

@Data
public class FolderCreate {
    private String type;
    private String id;
    @JsonProperty("sequence_id")
    private String sequenceId;
    private String etag;
    private String name;
    @JsonProperty("created_at")
    private Date createdAt;
    @JsonProperty("modified_at")
    private Date modifiedAt;
    private String description;
    private int size;
    @JsonProperty("path_collection")
    private PathCollection pathCollection;
    @JsonProperty("created_by")
    private User createdBy;
    @JsonProperty("modified_by")
    private User modifiedBy;
    @JsonProperty("trashed_at")
    private Date trashedAt;
    @JsonProperty("purged_at")
    private Date purgedAt;
    @JsonProperty("content_created_at")
    private Date contentCreatedAt;
    @JsonProperty("content_modified_at")
    private Date contentModifiedAt;
    @JsonProperty("owned_by")
    private User ownedBy;
    @JsonProperty("shared_link")
    private String sharedLink;
    @JsonProperty("folder_upload_email")
    private String folderUploadEmail;
    private Parent parent;
    @JsonProperty("item_status")
    private String itemStatus;
    @JsonProperty("item_collection")
    private ItemCollection itemCollection;
}
