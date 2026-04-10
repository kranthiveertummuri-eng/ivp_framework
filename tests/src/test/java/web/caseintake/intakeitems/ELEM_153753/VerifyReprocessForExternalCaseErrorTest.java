package web.caseintake.intakeitems.ELEM_153753;

import data.models.box.InboxStatusUpdateConfigModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.ClickOnSettingDropdownAndReprocessIntake;
import domain.web.featuresimpl.chromium.ClickOnViewErrorValidateMessageAndClosePopup;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemStatus.ERROR_CASE_NOT_CREATED;

public class VerifyReprocessForExternalCaseErrorTest extends CIBaseWebTest {
    private InboxComponentModel intakeModel;
    String errorMessage = "Mandatory field is missing, at least one event must be present-Testing purpose " + RandomStringUtils.randomAlphabetic(5);

    @TmsLinks({@TmsLink("ELEM-158780")})
    @Description("CI | Manual Intake | Verify the user is able to Reprocess the Intake status marked as \"External Error: Case Not Created\" from argus")
    @Test(groups = {"ELEM-158780", "SanityV8", "CIOnly"})
    public void verifyReprocessForExternalCaseErrorTest() {
        intakeModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeModel, getCaseModel()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intakeModel))
                .add(new UpdateIntakeStatusViaComputeAPIFeature(getIntakeStatusConfigModel()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(errorMessage))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup("Error Code: ERR_CMP_44218"))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakeModel))
                .trigger();

    }
    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US)
                .build();
    }
    private InboxStatusUpdateConfigModel getIntakeStatusConfigModel() {
        return InboxStatusUpdateConfigModel.builder()
                .intakeNumber(intakeModel.getIntakeItem())
                .safetySystemCaseId("")
                .status(ERROR_CASE_NOT_CREATED)
                .actionTaken("Case Error")
                .errorDescription(errorMessage)
                .payloadType("CaseData")
                .build();
    }
}