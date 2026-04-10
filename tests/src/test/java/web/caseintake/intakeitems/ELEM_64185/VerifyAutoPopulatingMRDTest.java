package web.caseintake.intakeitems.ELEM_64185;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupAndOpenIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditInitialFollowUpFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsUsingDataBaseFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyAutoPopulatingMRDTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-65340"), @TmsLink("ELEM-65342")})
    @Description("Intake record created from Inbox with Email channel -> 'Doc.Ex.Canonical_file_ID' is blank " +
            "for corresponding SD record -> LRDate, CRDate and MRDate populated by the date of Inbox creation -> " +
            "make MRD blank -> MRD populated with the value from LRD")
    @Test
    public void verifyAutoPopulatingMRDTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AcceptSourceGroupAndOpenIntakeFeature(inbox, sdDto))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInitialFollowUpFieldsFeature(inbox, getModel()))
                .add(new EditInitialFollowUpFeature(inbox, getDeletedMRDModel()))
                .add(new VerifyInitialFollowUpFieldsFeature(inbox, getModel()))
                .add(new VerifyInitialFollowUpFieldsUsingDataBaseFeature(inbox, List.of("", "")))
                .trigger();
    }

    private InitialFollowUpComponentModel getModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private InitialFollowUpComponentModel getDeletedMRDModel() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate("")
                .build();
    }
}