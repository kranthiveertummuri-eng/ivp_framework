package web.beryllium.CI.jdrug.v_7;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.objects.JDrugSnowflake;
import db.models.RefIdfDrugDictModel;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.jdrug.ELEM_135730_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_135730_CI_VerifyUserIsAbleToSeeFollowingListOfFieldsToBeDisplayedForSelectedJdrugAndWhoddRecordOnPreviewScreen extends NoLoginWebTest {
    private List<String> jDrugLabelsOnPreviewScreen;
    private List<String> whoDrugLabelsOnPreviewScreen;
    private IntakeComponentModel intakeModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135730_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();

        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        jDrugLabelsOnPreviewScreen = List.of(
                UiSheetLabelsFromSnowflake_D_L.DRUG_NAME__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FORMULATION__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_ABBREVIATION__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_CODE__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DRUG_CODE__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DRUG_CODE_COMPARTMENT_1__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DRUG_CODE_COMPARTMENT_2__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.USAGE_COMPARTMENT_1__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.USAGE_COMPARTMENT_2__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.COMMON_NAME_COMPARTMENT__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STANDARD_NAME_CODE__JDRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MAINTENANCE_FLG__JDRUG_BROWSER__RESULTS.getLocalizedLabel()
        );
        whoDrugLabelsOnPreviewScreen = List.of(
                UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.WHODRUG_CODE__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.COUNTRY__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GENERIC__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FORMULATION__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.INGREDIENTS__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MAH__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.ATC_CODE__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.ATC_DESCRIPTION__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STRENGTH__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__WHODRUG_BROWSER__RESULTS_ELABORATIVE_FIELDS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID_VERSION_DATE__WHODRUG_BROWSER__RESULTS.getLocalizedLabel()
        );
    }

    @TmsLinks({@TmsLink("ELEM-135730")})
    @Test(groups = {"Beryllium", "ELEM-135730", "Japan", "Formal", "V7"},
            description = "CI/CP | JDrug Browser -> Verify user is able to see following list of fields to be displayed for selected JDrug and WHODD record on Preview Screen")
    public void ELEM_135730_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_135730_Impl(productNameAsReported, jDrugLabelsOnPreviewScreen, whoDrugLabelsOnPreviewScreen)).trigger();
    }
}