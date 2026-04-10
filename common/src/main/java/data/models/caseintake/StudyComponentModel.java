package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class StudyComponentModel {
    private String protocolId;
    private String protocolNumber;
    private String studyType;
    private String studyName;
    private String projectId;
    private String studySite;
    private String phase;
    private String studyTitle;
    private Boolean isCoded;

}
