package data.models.csrinfo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EssExpBody {
    private String actionTaken;
    private String safetySystemCaseId;
    private String status;
    private String dateTimeMDNTransmitted;
}