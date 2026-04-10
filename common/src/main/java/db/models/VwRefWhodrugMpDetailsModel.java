package db.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class VwRefWhodrugMpDetailsModel {
    private String productName;
    private String genericName;
    private String countyName;
    private String medicinalProdId;
    private String formulation;
    private String ivpFormulationId;
    private String strength;
    private String ivpStrength;
    private String ivpStrengthUnit;
    private String mah;
    private String ingredients;
    private String whoDrugDateVersion;
    private String atcDescription;
}
