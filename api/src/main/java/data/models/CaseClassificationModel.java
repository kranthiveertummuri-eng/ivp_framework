package data.models;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
@Data
@Getter
public class CaseClassificationModel {
    private boolean isSelectAll;
    private boolean isDeselectAll;
    private boolean isSelectValues;
    private boolean isVerifyValues;
}
