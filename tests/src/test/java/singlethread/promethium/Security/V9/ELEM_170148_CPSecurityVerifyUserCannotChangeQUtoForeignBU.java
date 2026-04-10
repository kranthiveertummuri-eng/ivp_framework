package singlethread.promethium.Security.V9;

import data.constans.UIErrors;
import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.OwnerType;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.inboxitems.ChangeOwnerThroughWorklistActionsMenuFeature;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyChangeOwnerErrorMessageAndCloseFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseprocessing.ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmail_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_170148_CPSecurityVerifyUserCannotChangeQUtoForeignBU extends NoLoginWebTest {

    private CaseComponentModel caseModel, caseModel2, caseModel3;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170148() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();

        caseModel2 = CaseComponentModel.builder()
                .caseOwner(AppUser.MULTI_BU_GEN_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();

        caseModel3 = CaseComponentModel.builder()
                .caseOwner(AppUser.MULTIBU_CP_SUPER_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-170148")})
    @Description("Security | CP - Case | Verify user cannot change the QU to a foreign BU of case records")
    @Test(groups = {"ELEM-170148", "V9","SanityV9","Sanity","Promethium"})
    public void ELEM_170148_SecurityIntakeVerifyUserShouldNotBeAbleToChangeIntakeQueueAndSystemShouldShowAnErrorMessageWhileSubmitTheQueueChangeOwnership() {
        //Case 1
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CP_SUPER_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_US_GBL)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();

        add(new NavigateToCase(caseModel.getCaseId())).trigger();

        //Step 1-4
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_1, SfAppName.CASE_PROCESSING)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature(caseModel.getCaseNumber(), AppUserGroup.QU_US_DATA_ENTRY.getName(),OwnerType.QUEUES.getName())).trigger();
    }
}
