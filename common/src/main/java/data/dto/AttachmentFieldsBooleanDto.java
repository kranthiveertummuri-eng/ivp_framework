package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class AttachmentFieldsBooleanDto {
    private Boolean type;
    private Boolean dateAttached;
    private Boolean description;
    private Boolean literatureArticle;
    private Boolean invalidJustification;
    private Boolean invalidJustificationOther;
    private Boolean validJustificationOther;
    private Boolean containsPII;
    private Boolean documentValidity;
    private Boolean Attachment;

}
