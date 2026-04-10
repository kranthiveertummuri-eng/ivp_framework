package web.caseintake.intakeitems.print.ELEM_83122;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakePrintProtectConfidentialityCheckboxFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyITAFFIntakePrintTest extends CIBaseWebTest {

    SDDto sdDto;
    private final String FIRST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-83882")})
    @Description("CI | Intake Print | 'PII Protected' = Y for AFF BU AND for Global BU -> Source of AE - AFF BU -> " +
            "\"Protect Confidentiality\" checkbox = TRUE AND disabled -> " +
            "Generated Print report has PROTECTED values for PII fields")
    @Test(enabled = false)
    public void verifyITAFFIntakePrintTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("IT Affiliate BU"), "PII protected value was changed!");

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
        sdDto = getSdModelByFileName(TAKEDA);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedTakedaModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger(AppUser.IT_AFFILIATE_USER);

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        new ConsumerIntakeRecordDataRepo().updatePatientFirstName(intake.getId(), FIRST_NAME);

        add(new VerifyIntakePrintProtectConfidentialityCheckboxFeature(intake, false, true))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyPatientCasePrintPIIReportFeature(intake, getPatientModel(), false))
                .triggerWithoutLogin();
    }

    private SDDto getExtractedTakedaModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .build();
    }
}
