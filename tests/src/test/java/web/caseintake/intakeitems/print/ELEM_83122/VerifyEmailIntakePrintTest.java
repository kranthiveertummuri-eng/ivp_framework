package web.caseintake.intakeitems.print.ELEM_83122;

import data.dto.PrintDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.ArrayList;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static org.testng.AssertJUnit.assertEquals;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyEmailIntakePrintTest extends CIBaseWebTest {

    SDDto sdDto;
    private String FIRST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-83999"), @TmsLink("ELEM-84002")})
    @Description("CI | Intake Print | 'PII Protected' = Y for Global BU -> Source of AE - Global BU (Email Intake) -> " +
            "\"Protect Confidentiality\" checkbox = TRUE/FALSE AND enabled -> Generated Print report has PROTECTED/ACTUAL values for PII fields")
    @Test(groups = {"ELEM-83999", "ELEM-84002","SanityV7", "IntakePrint"})
    public void verifyEmailIntakePrintTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        new ConsumerIntakeRecordDataRepo().updatePatientFirstName(intake.getId(), FIRST_NAME);

        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))

                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .triggerWithoutLogin();
    }
    private List<PrintDto> getVerifyPrintModel(boolean isProtected) {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "First Name", isProtected ? "PROTECTED" : FIRST_NAME));
        return model;
    }
}
