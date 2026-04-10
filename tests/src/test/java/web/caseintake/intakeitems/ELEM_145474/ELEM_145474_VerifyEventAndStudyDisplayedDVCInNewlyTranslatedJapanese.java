package web.caseintake.intakeitems.ELEM_145474;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.CaseErrors;
import data.picklists.Section;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseErrorComponentValidationRulesFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class ELEM_145474_VerifyEventAndStudyDisplayedDVCInNewlyTranslatedJapanese extends CIBaseWebTest {

    private CaseErrorWarningDto productError;
    private CaseErrorWarningDto studyError;
    List<CaseErrorWarningDto> errorList;
    private E2bDto e2bDto;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_145474() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        e2bDto = E2bDto.builder()
                .e2bType(E2bType.PMDA)
                .xmlName("PMDAFileStudyNotEncoded")
                .build();

        productError = CaseErrorWarningDto.builder()
                    .section(Section.PRODUCT.getValue())
                    .message(LocalizationUtils.translate(CaseErrors.SUSPECT_PRODUCT_IS_NOT_ENCODED.getName()))
                    .build();

        studyError = CaseErrorWarningDto.builder()
                .section(LocalizationUtils.translate(Section.STUDY.getValue()))
                .message(LocalizationUtils.translate(CaseErrors.STUDY_IS_NOT_ENCODED.getName()))
                .build();

        errorList = List.of(studyError, productError);
    }

    @TmsLinks({@TmsLink("ELEM-145474")})
    @Description("Full IVP | JP | Event & Study | Verify the DVC displays in the newly translated Japanese.")
    @Test(groups = {"ELEM-145474", "Sanity", "Regression", "Formal", "V8", "Japan", "CI"})
    public void ELEM_145474_VerifyEventAndStudyDisplayedDVCInNewlyTranslatedJapanese() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).triggerWithoutLogin();

        String inboxItem = APIPageFactory.getInboxQuery().getInboxById(e2bDto.getInboxId());

        InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                .id(e2bDto.getInboxId())
                .inboxItem(inboxItem)
                .build();

        add(new VerifyCaseErrorComponentValidationRulesFeature(inboxItemModel, errorList, true)).triggerWithoutLogin();
    }
}