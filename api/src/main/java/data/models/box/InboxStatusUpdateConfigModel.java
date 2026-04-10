package data.models.box;

import data.enums.caseintake.ItemStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InboxStatusUpdateConfigModel implements IConfigHandler {
    private String intakeNumber;
    private String safetySystemCaseId;
    private ItemStatus status;
    private String actionTaken;
    private String errorDescription;
    private String payloadType;
}
