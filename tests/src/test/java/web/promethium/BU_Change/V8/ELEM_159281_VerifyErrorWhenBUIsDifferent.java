package web.promethium.BU_Change.V8;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeAndVerifyErrorMessage;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyRecordBUColumnValue;
import domain.web.featuresimpl.caseintake.search.OpenGlobalSearchItemAndVerifyErrorMessage;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

public class ELEM_159281_VerifyErrorWhenBUIsDifferent extends CIBaseWebTest {
    private InboxComponentModel inboxItemModel;
    private IntakeComponentModel intakeModel;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("ELEM-159281")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159281_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159281")})
    @Test(groups = {"ELEM-159281", "Smoke", "English", "V8", "SmokeV8"},
            description = "Security | Foreign BU | CI | Verify error message where user BU is not same as record BU.")
    public void ELEM159281_CI() {
        //Switch BU to Safety Review BU and create intake
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW))
                .add(new CreateIntakeFeature(AppUser.ALL_BU_FULL_IVP_USER, intakeModel))
                .trigger(AppUser.ALL_BU_FULL_IVP_USER);

        //Switch BU to US BU and trying searching and opening the different BU intake records
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_US_GBL))
                .add(new SearchForIntakeFeature(TestContext.getIntakeNumber(), ItemsCategory.GENERAL, true))
                .add(new VerifyRecordBUColumnValue(TestContext.getIntakeNumber(), BusinessUnit.BU_SAFETY_REVIEW.getName()))
                .add(new OpenIntakeAndVerifyErrorMessage())
                .triggerWithoutLogin();

        //Switch BU to EU BU and create inbox item
        TestContext.setAppUser(AppUser.ALL_BU_FULL_IVP_USER);
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_EU_GBL))
                .add(new SendE2BFeature(e2bDto))
                .triggerWithoutLogin();

        String inboxItem = APIPageFactory.getInboxQuery().getInboxById(e2bDto.getInboxId(), AppUser.ALL_BU_FULL_IVP_USER);
        inboxItemModel = InboxComponentModel.builder()
                .id(e2bDto.getInboxId())
                .inboxItem(inboxItem)
                .build();

        //Switch BU to US BU and trying searching and opening the different BU inbox records
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.ALL_BU_FULL_IVP_USER.getName()))
                .add(new SwitchBusinessUnitFeature(BusinessUnit.BU_US_GBL))
                .add(new OpenGlobalSearchItemAndVerifyErrorMessage(inboxItemModel.getInboxItem(), true))
                .triggerWithoutLogin();
    }
}
