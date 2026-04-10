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
public class WHODDSearchFieldsDto {
    private String productType;
    private String country;
    private String productName;
    private String ingredient;
    private List<String> possibleIngredients;
    private List<String> IngredientsList;
    private Boolean fullSearch;
    private String formulation;
    private String strengthAndUnit;
    private String concentration;
    private String concentrationUnit;
    private String medicalProductId;
    private String atcCodeDescription;
    private String mah;
}
