package web.promethium.Security.V8;

import data.constans.UIErrors;
import data.constans.UIMessages;
import data.dto.EmailDto;
import data.dto.RecordPageHeaderDto;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyRecordPageHeaderFields;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyToasterPopupDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmail_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_122742_Security_Inbox_VerifyReassignmentOfAnInboxToBuQueueUsingIntakeUserAndSupervisorUser extends NoLoginWebTest {

    private final EmailDto emailDto = EmailDto.builder()
            .attachmentFileName(StorageFileName.CIOMS.getName())
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_122742() {
    }

    @TmsLinks({@TmsLink("ELEM-122742")})
    @Description("Security | Inbox | Verify reassignment of an inbox to BU Queue using Intake User and Supervisor user")
    @Test(groups = {"ELEM-122742", "Sanity", "V8", "Promethium"})
    public void ELEM_122742_Security_Inbox_VerifyReassignmentOfAnInboxToBuQueueUsingIntakeUserAndSupervisorUser() {

        add(new LoginAndSendEmail_Impl(emailDto, AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(emailDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature(UIErrors.THIS_FIELD_IS_REQUIRED)).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecord(AppUserGroup.QU_US_INBOX.getName(),
                        APIPageFactory.getInboxQuery().getInboxNameByInboxID(emailDto.getInboxId()))).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder().owner(AppUserGroup.QU_US_INBOX.getName()).build())).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new NavigateToInbox_Impl(emailDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecord(AppUserGroup.QU_US_INBOX.getName(),
                        APIPageFactory.getInboxQuery().getInboxNameByInboxID(emailDto.getInboxId()))).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder().owner(AppUserGroup.QU_US_INBOX.getName()).build())).trigger();

    }
}
