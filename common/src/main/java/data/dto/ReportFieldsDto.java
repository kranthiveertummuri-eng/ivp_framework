package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ReportFieldsDto {
    private String section;
    private String subsection;
    private String fieldLabel;
    private String caseValue;
    private String intakeValue;
}