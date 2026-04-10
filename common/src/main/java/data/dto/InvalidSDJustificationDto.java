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
public class InvalidSDJustificationDto implements EditableModel<InvalidSDJustificationDto> {
    String notRequired;
    String other;
    String validJustification;
    String invalidJustification;

    @Override
    public InvalidSDJustificationDto editOf(InvalidSDJustificationDto model) {
        InvalidSDJustificationDto.InvalidSDJustificationDtoBuilder builder = InvalidSDJustificationDto.builder();
        builder.notRequired(notRequired == null ? model.getNotRequired() : notRequired);
        builder.other(other == null ? model.getOther() : other);
        builder.other(validJustification == null ? model.getValidJustification() : validJustification);
        return builder.build();
    }
}
