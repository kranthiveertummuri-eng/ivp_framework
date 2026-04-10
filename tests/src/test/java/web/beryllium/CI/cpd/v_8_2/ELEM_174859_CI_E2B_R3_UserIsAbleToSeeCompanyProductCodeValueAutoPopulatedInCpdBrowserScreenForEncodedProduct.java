package web.beryllium.CI.cpd.v_8_2;

import data.dto.CPDSearchFieldsForDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.VerifyProductIngredientValueOfDisplayFieldFeature;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EditProductAndOpenCpdBrowserFeature;
import domain.web.featuresimpl.caseintake.product.VerifyCpdSearchFieldValuesFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_174859_CI_E2B_R3_UserIsAbleToSeeCompanyProductCodeValueAutoPopulatedInCpdBrowserScreenForEncodedProduct extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_174859.getName())
            .build();

    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private RefProductHierarchyModel refProductHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174859() {
        refProductHierarchyModel = RefProductSnowflake.FRESH_AND_MINTY_TOOTHPASTE_PV_009LIC_0335.getProduct();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .companyProductCode(refProductHierarchyModel.getCompanyProductCode())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174859")})
    @Test(groups = {"Beryllium", "ELEM-174859", "Formal", "English", "V8.2"},
            description = "v8.2 | CI | E2B R3 | CPD | Verify user is able to see 'Company Product code' value auto populated in CPD browser screen for encoded product")
    public void ELEM_174859_CI_E2B_R3_UserIsAbleToSeeCompanyProductCodeValueAutoPopulatedInCpdBrowserScreenForEncodedProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new EditProductAndOpenCpdBrowserFeature(refProductHierarchyModel.getApprovalName())).trigger();
        add(new VerifyCpdSearchFieldValuesFeature(cpdSearchFieldsForDto)).trigger();

    }

}