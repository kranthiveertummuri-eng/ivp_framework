package web.polonium.CI.ack.V8;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeACKStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.chromium.OpenCaseIntakeAppAndOpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_167742_VerifyACKGeneratedForR3MultipleICSRWithDVRIssueTest extends NoLoginWebTest {

    CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.FR)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167742")})
    @Description("E2B ACK Generation | MULTIPLE ICSR | Verify if ACK is generated for multiple intakes statuses with " +
            "R3 profile (1 Intake not created due to DVR issue)")
    @Test(groups = {"ELEM-167742", "Formal", "Regression", "ACK", "R3", "SanityV8"})
    public void ELEM_167742_VerifyACKGeneratedForR3MultipleICSRWithDVRIssueTest() {
        add(new CreateCaseFeature(caseModel)).trigger();
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_MULTIPLE_ICSR_1_DVR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        add(new AcceptAllGroupsFeature(inboxItemModel)).trigger();
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());
        Selenide.sleep(40000);
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(0))).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new UpdateCaseIntakeStatusFeature(intakes.get(1), caseModel.getCaseNumber(), getCaseCompareModel())).trigger();
        Selenide.sleep(20000);
        add(new LoginAnotherUserFeature(AppUser.CI_CP_EU_GBL_USER)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new CaseMergeFeature()).trigger();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakes.get(1).getId())).trigger();
        add(new VerifyIntakeACKStatusFeature(intakes.get(1), ACKStatus.POSITIVE_ACK.getName())).trigger();
        add(new VerifyIntakeACKStatusFeature(intakes.get(0), ACKStatus.POSITIVE_ACK.getName())).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), UserType.EU_STANDARD_USER)).trigger();

    }

    private CaseCompareDto getCaseCompareModel() {
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }
}
