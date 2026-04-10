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

public class VerifyCAAFFIntakePrintTest extends CIBaseWebTest {

    SDDto sdDto;
    private String FIRST_NAME = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-84005")})
    @Description("CI | Intake Print | 'PII Protected' = N for AFF BU AND 'PII Protected' = Y for Global BU -> " +
            "Source of AE - AFF BU -> 'Include PII' checkbox = false AND disabled -> " +
            "Generated Print report has PROTECTED values for PII fields")
    @Test(groups = {"ELEM-84005", "SanityV7", "IntakePrint"}, enabled = false)
    public void verifyCAAFFIntakePrintTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");
        assertEquals("N", SOQLHelpers.getPIIProtectedValueByBU("CA Affiliate BU"), "PII protected value was changed!");

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealCAAffiliateEmailInboxItem();
        //user outdated
//        UserModel canadaAffiliateUser = UserHelper.UserClient.createCAAffiliateIntakeUser_1();
        sdDto = getSdModelByFileName(TAKEDA);
        add(new ChangeOwnerFromRecordFeature(inbox, "TO_UPDATE"))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedTakedaModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()));
//                .trigger(canadaAffiliateUser);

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
