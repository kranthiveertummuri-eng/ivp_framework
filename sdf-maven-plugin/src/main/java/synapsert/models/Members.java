package synapsert.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Members {
    String id;
    String testCaseSummary;
    String tcID;
    String tpId;
    String testCaseKey;
    String testPlanKey;
}
