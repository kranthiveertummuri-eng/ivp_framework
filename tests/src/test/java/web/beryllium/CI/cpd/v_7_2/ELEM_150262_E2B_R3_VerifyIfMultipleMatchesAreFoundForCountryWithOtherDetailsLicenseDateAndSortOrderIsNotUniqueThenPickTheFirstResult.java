package web.beryllium.CI.cpd.v_7_2;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import db.objects.RefProductSnowflake;
import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_150262_E2B_R3_VerifyIfMultipleMatchesAreFoundForCountryWithOtherDetailsLicenseDateAndSortOrderIsNotUniqueThenPickTheFirstResult extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("ELEM-150262_R3")
            .build();

    private ProductComponentModel productComponentModel1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_150262_E2B_R3() {
        RefProductHierarchyModel product1 = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0085.getProduct();
        productComponentModel1 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.IVP_GENERIC_1)
                .formulation(product1.getFormulationLocalized())
                .concentration(product1.getStrength())
                .licenseName(product1.getLicenseName())
                .licenseNumber(product1.getLicenseNumber())
                .concentrationUnit(product1.getStrengthUnitLocalized())
                .countryWhereDrugWasObtained(product1.getCountryLocalized())
                .drugAuthorizationCountry(product1.getCountryLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-150262")})
    @Test(groups = {"Beryllium", "ELEM-150262", "UAT", "English", "V7.2"},
            description = "UAT | E2B R3| Verify if multiple matches are found for country with other details(License date and sort order is not unique) then pick the first result")
    public void ELEM150262_CI_E2B_R3() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productComponentModel1))).trigger();
    }
}
