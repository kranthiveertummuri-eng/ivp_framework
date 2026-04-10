package web.caseintake.intakeitems.ELEM_59054;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.R2_STUDY_ENCODED;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyIntakeVisibilityForStudySectionTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-59918")})
    @Description("Verify Intake visibility if Intake item includes Study information")
    @Test (groups = {"ELEM-59918", "SanityV7", "Intake", "Access"})
    public void verifyIntakeVisibilityForStudySectionTest() {
        File file = getUniqueE2bR2Form(R2_STUDY_ENCODED);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new VerifyAccessToIntakeFeature(inboxItemModel, false))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }
}


