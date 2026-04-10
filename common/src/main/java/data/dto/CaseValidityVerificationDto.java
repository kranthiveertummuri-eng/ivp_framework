package data.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CaseValidityVerificationDto {
    private boolean isJustificationEnabled;
    private boolean isDescriptionEnabled;

}
