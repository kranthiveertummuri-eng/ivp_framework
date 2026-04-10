package web.caseintake.inboxitems.ELEM_121552;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxReassignmentWarningFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3Form;

public class ITriageDTDXSDTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-124695")})
    @Description("CI | iTriage | Single ICSR | E2E | Exception: E2B DTD/XSD Validation Failed")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void iTriageDTDXSDTest() {
        File file = getUniqueE2bR3Form("R3-ELEM-124695.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new VerifyInboxHeaderFeature(validationFailedModel(), ItemsCategory.TRIAGE))
                .add(new VerifyInboxReassignmentWarningFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName(), "Owner cannot be changed for Invalid Inbox status as its the end state of the record."))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private InboxComponentModel validationFailedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.INVALID)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.E2B_DTD_XSD_VALIDATION_FAILED)
                .build().editOf(inboxItemModel);
    }

}
