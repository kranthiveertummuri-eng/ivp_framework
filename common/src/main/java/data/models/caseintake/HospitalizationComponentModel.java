package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class HospitalizationComponentModel {
    private String startDate;
    private String duration;
    private String hospitalName;
    private String unit;
}
