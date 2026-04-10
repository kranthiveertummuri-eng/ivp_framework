package singlethread.promethium.Security.V8;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ELEM_157587_VerifyMultiBUAssignment extends CIBaseWebTest {
    private IntakeComponentModel intakeModel;
    private static final String ATTACHMENT_FILE_NAME = "CIOMS_ELEM100837.pdf";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157587_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-157587")})
    @Test(groups = {"ELEM-157587", "Smoke", "English", "V8", "SmokeV8"},
            description = "Multiple BU | CI App | Verify Case Intake or Inbox item is successfully assigned " +
                    "if the case intake user is part of the BU that of the Inbox or Intake Item is assigned to.")
    public void ELEM157587_CI() {
        //Switch BU to US Global BU and create intake
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_US_GBL))
                .add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        //Change Intake owner from US Global Intake Supervisor to US Global Intake User 1
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.ALL_BU_FULL_IVP_USER.getName()))
                .triggerWithoutLogin();

        //Create Inbox and Change record owner to US Global Intake User 1
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.ALL_BU_FULL_IVP_USER.getName()))
                .triggerWithoutLogin();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }
}
