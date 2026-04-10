package web.promethium.bulkAssignments;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyInboxBulkAssignment_ELEM169831Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyInboxBulkAssignment_ELEM170273Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class VerifyInboxBulkAssignments_ELEM170273 extends NoLoginWebTest {

    InboxComponentModel inbox1, inbox2, inbox3;
    String subjectLine;
    String justificationText;
    private IntakeComponentModel intakeModel1, intakeModel2, intakeModel3;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170273_CI() {
        //Pre-requisite - Creating 3 Inboxes [INBOX0001], [INBOX0002], [INBOX0003]
        String randomString = RandomString.make(10);
        subjectLine = "ELEM170273 " + randomString;
        justificationText = "REASON " + randomString;

        inbox1 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 1", StorageFileName.CIOMS);
        inbox2 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 2", StorageFileName.CIOMS);
        inbox3 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 3", StorageFileName.CIOMS);

        //Pre-requisite - Creating 3 Intakes [INTAKE0001], [INTAKE0002], [INTAKE0003]
        intakeModel1 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

        intakeModel2 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

        intakeModel3 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();


    }

    @TmsLinks({@TmsLink("ELEM-170273")})
    @Description("Security | CI | When multiple records are being assigned with combination of eligible " +
            "and non-eligible, then verify the records that are eligible should be assigned")
    @Test(groups = {"ELEM-170273", "Formal", "V9", "Promethium"})
    public void verifyInboxBulkAssignments_ELEM170273Test() {
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel1)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel2)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel3)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new VerifyInboxBulkAssignment_ELEM170273Impl(subjectLine, justificationText, List.of(inbox1, inbox2, inbox3),
                List.of(intakeModel1, intakeModel2, intakeModel3))).trigger();
    }
}
