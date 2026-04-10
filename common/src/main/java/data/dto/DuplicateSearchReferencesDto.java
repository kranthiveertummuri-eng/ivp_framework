package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class DuplicateSearchReferencesDto {
    private String type;
    private String referenceId;
    private String caseNumber;
}
