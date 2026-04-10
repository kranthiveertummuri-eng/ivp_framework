package web.caseintake.inboxitems.ELEM_149419;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxitems.NavigateToWorkListForInbox;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxStatus;
import domain.web.featuresimpl.caseintake.intakeitems.MarkItemAsInvalidAndSaveChangesFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValue;
import domain.web.featuresimpl.db.VerifySnowflakePicklistValueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class ELEM_149419_CI extends NoLoginWebTest {

    private final String patientInformationMissing = "患者情報がありません。";
    private final String reporterInformationMissing = "報告者情報がありません。";
    private final String eventInformationMissing = "事象情報がありません。";
    private final String suspectProductInformationMissing = "被験薬情報がありません。";

    private final Map<String, String> inboxInvalidReasons = new HashMap<>();
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.PMDA)
            .xmlName("PMDA_ELEM_120268_pos")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149419_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
    }

    @TmsLinks({@TmsLink("ELEM-149419")})
    @Test(groups = {"ELEM-149419", "Japan", "Regression", "Formal", "V7.2"},
            description = "CI | Inbox | Invalid Justification - 1 | Verify whether the Invalid Justification values displays in Japanese in the Inbox Invalid Worklist.")
    public void ELEM_149419_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        add(new SendE2BFeature(e2bDto)).trigger();
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.PATIENT_INFORMATION_MISSING, patientInformationMissing, String.format("There is no invalid justification %s on UI", patientInformationMissing))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(e2bDto.getInboxId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.PATIENT_INFORMATION_MISSING)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(e2bDto.getInboxId()), patientInformationMissing);

        add(new SendE2BFeature(e2bDto)).trigger();
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.REPORTER_INFORMATION_MISSING, reporterInformationMissing, String.format("There is no invalid justification %s on UI", reporterInformationMissing))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(e2bDto.getInboxId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.REPORTER_INFORMATION_MISSING)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(e2bDto.getInboxId()), reporterInformationMissing);

        add(new SendE2BFeature(e2bDto)).trigger();
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.EVENT_INFORMATION_MISSING, eventInformationMissing, String.format("There is no invalid justification %s on UI", eventInformationMissing))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(e2bDto.getInboxId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.EVENT_INFORMATION_MISSING)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(e2bDto.getInboxId()), eventInformationMissing);

        add(new SendE2BFeature(e2bDto)).trigger();
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.SUSPECT_PRODUCT_INFORMATION_MISSING, suspectProductInformationMissing, String.format("There is no invalid justification %s on UI", suspectProductInformationMissing))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(e2bDto.getInboxId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.SUSPECT_PRODUCT_INFORMATION_MISSING)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(e2bDto.getInboxId()), suspectProductInformationMissing);

        add(new NavigateToWorkListForInbox(GENERAL)).trigger();
        add(new VerifyInvalidJustificationColumnValue(inboxInvalidReasons)).trigger();
    }
}
