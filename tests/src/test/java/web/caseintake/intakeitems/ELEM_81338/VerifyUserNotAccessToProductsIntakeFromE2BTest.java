package web.caseintake.intakeitems.ELEM_81338;

import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.R2_SG_01_PG_04;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyUserNotAccessToProductsIntakeFromE2BTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-81907")})
    @Description("Intake item -> Intake created from Inbox via E2B with coded study -> User has access to the current " +
            "study group, but doesn't have access to the coded product-> User is able to see study information and product details")
    @Test(groups = {"ELEM-81907", "Sanity", "SanityV7", "Access"})
    public void verifyUserNotAccessToProductsIntakeFromE2BTest() {
        File file = getUniqueE2bR2Form(R2_SG_01_PG_04);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger();

        InboxComponentModel updatedModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
//        List<String> list = SOQLHelpers.getProductCodingStatusByIntakeIdList(updatedModel.getId());
//        list.stream().forEach(d -> assertTrue(d.equals("CODED")));

        add(new VerifyAccessToIntakeRecord(updatedModel, true))
                .triggerWithoutLogin();
    }
}
