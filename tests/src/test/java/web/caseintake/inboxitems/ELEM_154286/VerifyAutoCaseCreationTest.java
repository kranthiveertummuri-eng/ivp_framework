package web.caseintake.inboxitems.ELEM_154286;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.AutoCaseCreationFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.E2B_PVI;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;

public class VerifyAutoCaseCreationTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-157820"), @TmsLink("ELEM-157838"), @TmsLink("ELEM-167483")})
    @Description("Full IVP | E2B | Single ICSR | Verify Auto case creation when the E2B report is initial with no business errors")
    @Test(groups = {"ELEM-157820", "ELEM-157838", "ELEM-167483", "Formal", "SmokeV8", "CIOnlyMode"})
    public void verifyAutoCaseCreationTest() {
        File file = getUniqueE2bPviAutoCaseForm(E2B_PVI);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AutoCaseCreationFeature(inboxItemModel))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
}
