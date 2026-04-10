package web.promethium.PriorityAssignment.V8;

import data.dto.EmailDto;
import data.dto.RecordPageHeaderDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyRecordPageHeaderFields;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_160024_Auto_BU_Assignment_when_user_create_an_intake_from_Inbox_Email_Processing extends NoLoginWebTest {

    private EmailDto emailDto = EmailDto.builder().attachmentFileName(StorageFileName.CIOMS_V0_SAMPLE_1.getName()).build();

    @TmsLinks({@TmsLink("ELEM-160024")})
    @Test(groups = {"ELEM-160024", "SmokeV8", "Smoke", "V8"}, description = "Security PA | CI | Verify Auto BU Assignment when user create an intake from Inbox (Email Processing).")
    public void ELEM_160024() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(), true, true)).trigger();

        add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();

        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .inbox(TestContext.getInboxNumber())
                .businessUnit(BusinessUnit.BU_US_GBL.getName()).build())).trigger();
    }
}
