package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class JDrugSearchFieldsDto {
    private String jDrugCode;
    private String productName;
    private String genericName;
    private Boolean fullSearch;
}
