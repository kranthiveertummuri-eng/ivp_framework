package data.models.caseintake;

import data.picklists.DocumentTypeSnowflake;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;


@Builder
@Getter
@EqualsAndHashCode
@ToString
public class AttachmentComponentModel {
    private String attachmentName;
    private String attachments;
    private DocumentTypeSnowflake type;
    private String description;
    private Boolean containsPII;
    private LocalDateTime dateAttached;
    private Boolean validity;
}
