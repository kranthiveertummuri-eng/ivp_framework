package singlethread.promethium.Switch_BU.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterAllFieldsFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_156239_Security_PII_Protection_CI_App_Verify_multiple_BU_PII_access_for_the_same_user extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private InboxComponentModel inboxComponentModel;
    private ReportersComponentModel reportersComponentModelPiiAllowed;
    private ReportersComponentModel reportersComponentModelPiiRestricted;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156239() {
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-156239-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-156239-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        inboxComponentModel = InboxComponentModel.builder().intakeItem(intakeModel.getIntakeNumber()).build();

        reportersComponentModelPiiAllowed = ReportersComponentModel.builder()
                .title("Mr")
                .firstName("Steven")
                .middleName("J")
                .lastName("Corwin")
                .organizationInstitution("Washington Heights Family Health Center")
                .department("Endoscopy unit")
                .street("575 W 181st St")
                .streetAddress2("Apt 202")
                .city("New York")
                .country(CountrySnowflake.US)
                .stateOfProvince("New York")
                .county("New York")
                .postalCode("NY 10033")
                .phoneNumber("1 866-463-2778")
                .faxNumber("1 866-463-2778")
                .build();

        reportersComponentModelPiiRestricted = ReportersComponentModel.builder()
                .title(UIStrings.PROTECTED)
                .firstName(UIStrings.PROTECTED)
                .middleName(UIStrings.PROTECTED)
                .lastName(UIStrings.PROTECTED)
                .organizationInstitution(UIStrings.PROTECTED)
                .department(UIStrings.PROTECTED)
                .street(UIStrings.PROTECTED)
                .streetAddress2(UIStrings.PROTECTED)
                .city(UIStrings.PROTECTED)
                .country(CountrySnowflake.US)
                .stateOfProvince(UIStrings.PROTECTED)
                .county(UIStrings.PROTECTED)
                .postalCode(UIStrings.PROTECTED)
                .phoneNumber(UIStrings.PROTECTED)
                .faxNumber(UIStrings.PROTECTED)
                .email(UIStrings.PROTECTED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-156239")})
    @Description("Security | PII Protection (CI App) | Verify multiple BU PII access for the same user.")
    @Test(groups = {"ELEM-156239", "Sanity", "V8", "Promethium"})
    public void ELEM_156239_Security_PII_Protection_CI_App_Verify_multiple_BU_PII_access_for_the_same_user() {
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CI_SUPER_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_ONCOLOGY)).trigger();
        add(new VerifyReporterAllFieldsFeature(inboxComponentModel, reportersComponentModelPiiAllowed)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW.getName())).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
        add(new VerifyReporterAllFieldsFeature(inboxComponentModel, reportersComponentModelPiiRestricted)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_NS_CASES.getName())).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
        add(new VerifyReporterAllFieldsFeature(inboxComponentModel, reportersComponentModelPiiRestricted)).trigger();
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod_ELEM_156239() {
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_ONCOLOGY.getName())).trigger();
    }

}
