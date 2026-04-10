package data.models;

import data.enums.caseintake.ItemStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class IntakeStatusModel {
    private String intakeName;
    private ItemStatus intakeStatus;
    private String safetyCaseId;
}
