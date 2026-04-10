package web.caseintake.intakeitems.print.ELEM_83122;

import data.dto.PrintDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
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

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static org.testng.Assert.assertEquals;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class VerifyE2BIntakePrintTest extends CIBaseWebTest {

    private String FIRST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-84000"), @TmsLink("ELEM-84003")})
    @Description("CI | Intake Print | 'PII Protected' = Y for Global BU -> Source of AE - Global BU (E2B Intake) -> " +
            "'Protect Confidentiality' checkbox = TRUE/FALSE AND ENABLED -> Generated Print report has PROTECTED/ACTUAL values for PII fields")
    @Test(groups = {"ELEM-84000", "ELEM-84003","SanityV7", "IntakePrint"})
    public void verifyE2BIntakePrintTest() {
        File file = getUniqueE2bPviForm();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedModel()))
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

    private SDDto getExtractedModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private List<PrintDto> getVerifyPrintModel(boolean isProtected) {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "First Name", isProtected ? "PROTECTED" : FIRST_NAME));
        return model;
    }
}
