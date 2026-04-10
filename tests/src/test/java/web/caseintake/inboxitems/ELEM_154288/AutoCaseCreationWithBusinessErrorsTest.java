package web.caseintake.inboxitems.ELEM_154288;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.VerifyErrorsForFieldsOnCaseFullViewPageFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.NEW;
import static data.enums.caseintake.StorageFileName.PVI_BUSINESS_ERRORS;
import static data.picklists.CountrySnowflake.US;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;

public class AutoCaseCreationWithBusinessErrorsTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-158457"), @TmsLink("ELEM-158450")})
    @Description("Full IVP | E2B | Auto case creation failure | Verify the case is not create when the E2B report is initial with business errors")
    @Test(groups = {"ELEM-158457", "ELEM-158450", "SmokeV8", "Formal"})
    public void autoCaseCreationWithBusinessErrorsTest() {
        File file = getUniqueE2bPviAutoCaseForm(PVI_BUSINESS_ERRORS);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyIntakeHeaderFeature(getIntake()))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifyErrorsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedErrors()))
                .add(new VerifyModalWindowErrorFromIntakeFeature(inboxItemModel, "Please fix all business errors before creating a new case"))
                .add(new FillCaseOverviewComponentFeature(inboxItemModel, getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    private InboxComponentModel getIntake() {
        return InboxComponentModel.builder()
                .itemStatus(NEW)
                .ownerLastName("QU-US-INTAKE")
                .id(inboxItemModel.getId()).build();
    }
    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
    private final Map<String, String> fieldLabelsAndExpectedErrors() {
        return Map.of(UiSheetLabelsFromSnowflake_A_C.COUNTRY_OF_INCIDENCE__CASE_OVERVIEW__NA.getLocalizedLabel(), UIStrings.COUNTRY_OF_INCIDENCE_IS_MISSING);
    }
}
