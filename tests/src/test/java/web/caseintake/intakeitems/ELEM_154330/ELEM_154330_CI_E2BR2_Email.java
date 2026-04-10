package web.caseintake.intakeitems.ELEM_154330;

import data.dto.E2bDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeIntakeOwnerFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.polonium.ELEM_154330_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static utils.FileUtil.getSdModelByFileName;

public class ELEM_154330_CI_E2BR2_Email extends NoLoginWebTest {


    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    private CaseComponentModel caseComponentModel;
    SDDto sdModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154330_CI() {
        caseComponentModel = CaseComponentModel.builder()
                .mrdJustification("")
                .mrdJustificationDescription("")
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-154330")})
    @Description("CI | Email & E2B Intake | Case Overview | Addition of 'MRD Justification' & 'MRD Justification Description' field in Intake")
    @Test(groups = {"ELEM-154330", "SanityV8", "Regression", "Formal", "V8", "English"})
    public void ELEM_154330_CI_E2B_Email() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModel)).trigger();
        add(new ELEM_154330_Impl(TestContext.getIntakeNumber(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdModel = getSdModelByFileName(StorageFileName.CIOMS.getName());
        add(new NavigateToInbox_Impl(inbox.getId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(inbox.getId(), StorageFileName.CIOMS.getName(), false)).trigger();
        add(new ChangeIntakeOwnerFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(caseComponentModel)).trigger();
        add(new ELEM_154330_Impl(APIPageFactory.getIntakeQuery().getIntakeNameByInboxId(inbox.getId()), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdModel.getStorageFileType())
                .build();
    }
    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(StorageFileName.CIOMS.getName()), "application/pdf");
        return ciomsAttachment;
    }

}
