package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ReferenceComponentModel {
    private String type;
    private String referenceId;
    private String note;
    private String internalExternalId;
}