package singlethread.promethium.PriorityAssignment.V8;

import data.dto.E2bDto;
import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyRecordPageHeaderFields;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.E2B_R2_ELEM_160084;

@Listeners(utils.TestListener.class)
public class ELEM_160084_Auto_BU_Assignment_when_user_create_intake_from_Inbox_E2B_R2 extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(E2B_R2_ELEM_160084.getName())
            .build();

    @TmsLinks({@TmsLink("ELEM-160084")})
    @Test(groups = {"ELEM-160084", "Formal", "SanityV8", "Sanity", "V8"}, description = "Security PA | CI | Verify Auto BU Assignment when user create an intake from Inbox (E2B Processing - R2).")
    public void ELEM_160084() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CI_SUPER_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_ONCOLOGY)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .businessUnit(BusinessUnit.BU_ONCOLOGY.getName()).build())).trigger();
    }
}
