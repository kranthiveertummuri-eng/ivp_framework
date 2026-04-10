package data.dto;

import data.picklists.ActivityIndicator;
import data.picklists.LicenseProductTypeSnowflake;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LicenseForAdditionalProductCategoriesGridDto {
    String productName;
    LicenseProductTypeSnowflake licenseProductType;
    ActivityIndicator active;
}
