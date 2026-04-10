package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class AdditionalProductCategoriesGridDto {
    private String productName;
    private String licenseProductType;
}
