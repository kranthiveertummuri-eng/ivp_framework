package web.promethium.SmartWorkflow.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.ELEM_150063_VerifyInvalidCaseClosure_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_150063_VerifyUserIsAbleToCloseWhenItIsInvalid extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-150063")})
    @Description("To verify user able to close case directly when case is INVALID")
    @Test(groups = {"ELEM-150063","SanityV8", "V8", "Promethium_Sanity"})
    public void verifyUserIsAbleToCloseWhenItIsInvalid_ELEM150063Test() {
        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-150063").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-150063").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser)).trigger();
        add(new ELEM_150063_VerifyInvalidCaseClosure_Impl()).trigger();
    }
}
