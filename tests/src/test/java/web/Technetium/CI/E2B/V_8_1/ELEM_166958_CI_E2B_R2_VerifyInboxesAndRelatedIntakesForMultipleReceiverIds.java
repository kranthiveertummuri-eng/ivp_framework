package web.Technetium.CI.E2B.V_8_1;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CloseSection;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.*;

public class ELEM_166958_CI_E2B_R2_VerifyInboxesAndRelatedIntakesForMultipleReceiverIds extends NoLoginWebTest {

    InboxComponentModel inboxItemModel1, inboxItemModel2 ;
    private ReportersComponentModel reportersComponentModel;
    private PatientComponentModel patientComponentModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166958() {

        File file1 = getUniqueE2bR2NewForm(StorageFileName.E2B_ELEM_166958);
        inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file1);

        File file2 = getUniqueE2bR2FormWithReceiver2(StorageFileName.E2B_ELEM_166958);
        inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);

        reportersComponentModel = ReportersComponentModel.builder()
                .contactCorrespondence("No")
                .title("Mr")
                .firstName("Test")
                .country(CountrySnowflake.US)
                .build();

        patientComponentModel = PatientComponentModel.builder()
                .initials("Miss")
                .gender("Female")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166958")})
    @Description("V8.1 | E2B-R2 | Verify the creation of inboxes and related intakes for multiple receiver ids from single sender id")
    @Test(groups = {"ELEM-166958", "Formal", "V8", "Regression"})
    public void ELEM_166958_CI_E2B_R2_VerifyInboxesAndRelatedIntakesForMultipleReceiverIds() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxItemModel1, getSDModel(inboxItemModel1))).trigger();
        InboxComponentModel intake1 = SOQLHelpers.getIntakeFromInboxId(inboxItemModel1, UserType.STANDARD_USER);
        add(new WaitUntilInboxProcessedFeature(inboxItemModel2, getSDModel(inboxItemModel2))).trigger();
        InboxComponentModel intake2 = SOQLHelpers.getIntakeFromInboxId(inboxItemModel2, UserType.STANDARD_USER);

        add(new ChangeOwnerFromIntakeRecordFeature(intake1, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new VerifyReporterAllFieldsFeature(reportersComponentModel)).trigger();
        add(new CloseSection(intake1)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModel)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake2, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new VerifyReporterAllFieldsFeature(reportersComponentModel)).trigger();
        add(new CloseSection(intake2)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModel)).trigger();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }
}
