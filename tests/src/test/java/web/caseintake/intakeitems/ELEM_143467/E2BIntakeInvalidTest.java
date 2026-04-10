package web.caseintake.intakeitems.ELEM_143467;


import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class E2BIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144610"), @TmsLink("ELEM-142610")})
    @Description("[U] Case Intake | Full IVP - True | E2B Intake |Verify New Columns into invalid worklist in Case intake app")
    @Test(groups = {"ELEM-144610", "Regression", "Formal", "V7.2"})
    public void e2BIntakeInvalidTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intake, GENERAL, false))
                .add(new SearchForIntakeFeature(intake, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intake.getIntakeItem(), "Invalid Justification", InboxInvalidReason.PATIENT_INFORMATION_MISSING.getName()))
                .add(new VerifyInvalidJustificationColumnValueFeature(intake.getIntakeItem(), "Invalidated By", AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .triggerWithoutLogin();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Invalidity Date",
                "Invalidated By",
                "Source of Case",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Invalid Justification",
                "Invalid Justification Other");
    }
}