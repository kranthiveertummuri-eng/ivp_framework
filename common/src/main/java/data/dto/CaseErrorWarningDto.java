package data.dto;

import lombok.*;
import data.models.EditableModel;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class CaseErrorWarningDto implements EditableModel<CaseErrorWarningDto> {
    String severity;
    String section;
    String message;

    @Override
    public CaseErrorWarningDto editOf(CaseErrorWarningDto model) {
        CaseErrorWarningDto.CaseErrorWarningDtoBuilder builder = CaseErrorWarningDto.builder();
        builder.severity(severity == null ? model.getSeverity() : severity);
        builder.section(section == null ? model.getSection() : section);
        builder.message(message == null ? model.getMessage() : message);
        return builder.build();
    }
}
