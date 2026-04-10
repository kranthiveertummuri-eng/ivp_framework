package web.caseintake.intakeitems.ELEM_142433;


import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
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

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.ItemsCategory.*;
import static data.enums.caseintake.StorageFileName.R2_COMPLEXRECORD_20CPD;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class MarkE2BIntakeAsValidTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    @TmsLinks({@TmsLink("ELEM-144470")})
    @Description("CI | Mark Intake as Valid | Intake record is updated to Valid from Invalid status (Intake created by E2B)")
    @Test(groups = {"ELEM-144470","Formal", "SanityV7", "Regression","V7.2"})
    public void markE2BIntakeAsValidTest() {
        File file = getUniqueE2bR2Form(R2_COMPLEXRECORD_20CPD);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.US_SUPERVISOR_USER);
        add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intake, GENERAL, false))
                .add(new SearchForIntakeFeature(intake, INVALID, true))
                .add(new MarkIntakeValidFeature(intake, InboxValidReason.OTHER, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .add(new VerifyIntakeHeaderFeature(IntakeValues()))
                .add(new SearchForIntakeFeature(intake, INVALID, false))
                .add(new SearchForIntakeFeature(intake, ALL, true))
                .add(new SearchForIntakeFeature(intake, GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intake.getIntakeItem(),"Status" , IN_PROGRESS.getLabel()))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList()))
                .triggerWithoutLogin();
    }
    private InboxComponentModel IntakeValues(){
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .ownerLastName(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .id(inboxItemModel.getId()).build();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Assignee",
                "Source of Case",
                "Status",
                "E2B Form Type",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                UIStrings.JUSTIFICATION);
    }
}