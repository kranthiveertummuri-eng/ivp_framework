package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class StudyArmGridDto {
    private String studyArmName;
    private Boolean coded;
    private String studyArmPhase;
    private String studyArmStage;
    private String blindingType;
}
