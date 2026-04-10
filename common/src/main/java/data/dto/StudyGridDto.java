package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class StudyGridDto {
    private String protocolId;
    private Boolean coded;
    private String studyType;;
}
