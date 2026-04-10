package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class CPDSearchFieldsForDto {
    private String nameType;
    private String name;
    private Boolean countryRegionToggle;
    private String country;
    private List<String> licenseProductTypes;
    private List<String> productTypes;
    private String productType;
    private String formulation;
    private String ingredient;
    private List<String> possibleIngredients;
    private List<String> IngredientsList;
    private String strength;
    private String strengthUnit;
    private String companyProductCode;
    private Boolean fullSearch;
    private String withdrawnLicense;

}
