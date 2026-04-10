package synapsert.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ExistingCycle {
    Integer id;
    String name;
    String environment;
    String status;
    Boolean deleteable;
    Boolean aborted;
    Boolean active;
    String build;
    Boolean draft;
    String plannedStartDate;
    String plannedEndDate;
    String cycleStartedDate;
}
