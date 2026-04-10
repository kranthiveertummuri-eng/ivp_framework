package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class EventProductAssessmentComponentModel {
    private String eventPT;
    private String productName;
    private String seriousness;
}
