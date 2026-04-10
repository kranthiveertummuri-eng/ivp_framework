package singlethread.promethium.PriorityAssignment.V8;

import data.constans.UIStrings;
import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.event.EditEvent_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCPRecordPageHeaderFields;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_121254_Verify_Auto_BU_Assignment_when_user_is_adding_Event_Seriousness_Criteria_having_different_priority extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-121254")})
    @Test(groups = {"ELEM-121254", "SmokeV8", "Smoke", "V8"}, description = "Security | CP | Verify Auto BU Assignment when user is adding Event Seriousness Criteria having different priority")
    public void ELEM_121254_Verify_Auto_BU_Assignment_when_user_is_adding_Event_Seriousness_Criteria_having_different_priority() {

        String caseId = String.valueOf(TestData.csvMap.get("ELEM-163803-CASE01").getCSR_ID().get(0));
        String caseNumber = String.valueOf(TestData.csvMap.get("ELEM-163803-CASE01").getCSR_NUMBER().get(0));

        add(new LoginAndSwitchApp_Impl(AppUser.ALL_BU_FULL_IVP_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .businessUnit(BusinessUnit.BU_NS_CASES.getName()).build())).trigger();
        add(new EditEvent_Impl(EventEncodingTerms.FEVER, EventComponentModel.builder().congenitalAnomalyBirthDefect(true).build(), false)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new PassDataEntryStageFeature(InboxComponentModel.builder().id(caseId).build(), UIStrings.CORRECTED_DATA, AppUser.ALL_BU_FULL_IVP_USER, true)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseNumber, false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.ALL_BU_FULL_IVP_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_ONCOLOGY)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseNumber, true)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .businessUnit(BusinessUnit.BU_ONCOLOGY.getName()).build())).trigger();
    }

}
