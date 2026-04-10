package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import data.models.EditableModel;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class AttachmentsTableDto implements EditableModel<AttachmentsTableDto> {
    String documentName;
    String type;
    String dateAdded;
    String description;

    @Override
    public AttachmentsTableDto editOf(AttachmentsTableDto model) {
        AttachmentsTableDto.AttachmentsTableDtoBuilder builder = AttachmentsTableDto.builder();
        builder.documentName(documentName == null ? model.getDocumentName() : documentName);
        builder.type(type == null ? model.getType() : type);
        builder.dateAdded(dateAdded == null ? model.getDateAdded() : dateAdded);
        builder.description(description == null ? model.getDescription() : description);
        return builder.build();
    }


}
