package web.actinium.v_8_5;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.dto.InitialFollowUpGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.picklists.InitialFollowUp;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.EditAndSaveInitialFollowUpFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsFullViewFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpInInitialFollowUpGridFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.DateUtil;
import web.salesforce.NoLoginWebTest;

public class ELEM_178350_CI_E2B_R2_VerifySystemShouldNotTriggerMrdAutoCalculationWhenIntakeIsCreatedFromE2bInbox extends NoLoginWebTest {
    private final String initialMRD = "08-JUL-2022";
    private final String updatedCrdLrd = "07-JUL-2022";
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_FDA_178350.getName())
            .build();
    private final CaseComponentModel caseComponentModel = CaseComponentModel.builder()
            .manufacturerReceiptDate(initialMRD)
            .mrdJustification(UIStrings.EMPTY_STRING)
            .build();
    private final InitialFollowUpComponentModel initialFollowUpComponentModel = InitialFollowUpComponentModel.builder()
            .initialFollowUp(InitialFollowUp.EMPTY_STRING)
            .manufacturerReceiptDate(initialMRD)
            .centralReceiptDate(DateUtil.convertBackendDateToUIDate(DateUtil.getCurrentDateFormat()))
            .build();
    private final InitialFollowUpComponentModel updatedInitialFollowUpComponentModel = InitialFollowUpComponentModel.builder()
            .initialFollowUp(InitialFollowUp.EMPTY_STRING)
            .localReceiptDate(updatedCrdLrd)
            .centralReceiptDate(updatedCrdLrd)
            .build();
    private final InitialFollowUpGridDto initialFollowUpGridDto = InitialFollowUpGridDto.builder()
            .mrd(updatedCrdLrd)
            .build();
    private final InitialFollowUpGridDto initialFollowUpGridDtoStep8 = InitialFollowUpGridDto.builder()
            .initialFollowUp(InitialFollowUp.EMPTY_STRING.getName())
            .crd(updatedCrdLrd)
            .lrd(updatedCrdLrd)
            .build();


    @TmsLinks({@TmsLink("ELEM-178350")})
    @Test(groups = {"Actinium", "ELEM-178350", "Formal", "Sanity", "English", "V8.5"},
            alwaysRun = true, description = "CI | MRD Auto calculation | Verify system should not trigger MRD auto calculation, when Intake is created form e2b Inbox")
    public void ELEM_178350_CI_E2B_R2_VerifySystemShouldNotTriggerMrdAutoCalculationWhenIntakeIsCreatedFromE2bInbox() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        //Step 3-4
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModel)).trigger();
        //Step 5-7
        add(new VerifyInitialFollowUpFieldsFullViewFeature(initialFollowUpComponentModel)).trigger();
        //Step 8
        add(new EditAndSaveInitialFollowUpFeature(updatedInitialFollowUpComponentModel)).trigger();
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpGridDtoStep8)).trigger();
        //Step 9
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModel)).trigger();
        add(new VerifyInitialFollowUpInInitialFollowUpGridFeature(initialFollowUpGridDto)).trigger();
    }
}

