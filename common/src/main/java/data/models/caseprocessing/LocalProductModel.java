package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalProductModel {
    private String productName;
    private String approvalNameFormula;
    private String productIndicator;
    private String productCategory;
}
