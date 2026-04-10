package web.actinium.event.v8;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.VerifyProductValueOfCompanyProductCodeFieldFeature;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_Case_Seriousness_Criteria_In_Case_Overview_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_175198_CI_E2B_R3_VerifySystemPopulatingEventLevelMedicallyConfirmValuesFromIncomingXMLTEevents extends NoLoginWebTest {

    String label = UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_CONFIRMED__CASE_OVERVIEW__NA.getLocalizedLabel();

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_175198.getName())
            .build();

    @TmsLinks({@TmsLink("ELEM-175198")})
    @Test(groups = {"Actinium", "ELEM-175198", "Formal", "V8.2","V8"},
            description = "v8.2 | CI | E2B R3 | Verify system is populating event level Medically Confirm values from incoming XML to events")
    public void ELEM_175198_CI_E2B_R3_VerifySystemPopulatingEventLevelMedicallyConfirmValuesFromIncomingXMLTEevents() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new Verify_Case_Seriousness_Criteria_In_Case_Overview_Impl(label, UIStrings.EMPTY_STRING)).trigger();

    }

}
