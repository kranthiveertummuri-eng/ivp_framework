package data.models.box;

import lombok.Data;

@Data
public class Attachment {
    private String attachmentName;
    private String attachmentContentType;
    private BoxResponse boxResponse;
    private MetadataInfo metadataInfo;
}
