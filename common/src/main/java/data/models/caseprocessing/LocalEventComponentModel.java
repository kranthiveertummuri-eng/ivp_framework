package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalEventComponentModel {

    private String eventAsReported;
    private String eventAsReportedReportingLanguage;

}
