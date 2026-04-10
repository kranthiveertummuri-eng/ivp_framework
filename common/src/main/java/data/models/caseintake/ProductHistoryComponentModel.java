package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ProductHistoryComponentModel {
    private String indicationAsReported;
    private String productNameAsReported;
    private String reactionAsReported;
    private String startDate;
    private String endDate;
    private String namePartInventedName;
    private String namePartScientificName;
    private String namePartTrademarkName;
    private String namePartStrengthName;
    private String namePartFormName;
    private String namePartContainerName;
    private String namePartDeviceName;
    private String namePartIntendedUseName;
    private String mpidVersion;
}
