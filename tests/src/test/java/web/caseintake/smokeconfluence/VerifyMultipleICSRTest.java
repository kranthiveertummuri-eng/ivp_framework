package web.caseintake.smokeconfluence;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.GenerateICSRReportInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.R2_MULTIPLE_ICSR;
import static org.testng.Assert.assertTrue;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyMultipleICSRTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLink("23")
    @Description("Generate multiple ICSR")
    @Test
    public void generateMultipleICSRTest() {
        File file = getUniqueE2bR2Form(R2_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new GenerateICSRReportInboxFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        Selenide.sleep(10000);
        InboxComponentModel getUpdatedIntakeModel = SOQLHelpers.getIntakeByFileName(getSDModel().getFileName());

        assertTrue(SOQLHelpers.isDocumentExistByIntakeId(getUpdatedIntakeModel.getId(), getViewerSDModel().getFileName()),
                "E2B report is not attached to the Intake record");
        assertTrue(SOQLHelpers.isDocumentExistByIntakeId(getUpdatedIntakeModel.getId(), getOriginSDModel().getFileName()),
                "Original document is not attached to the Intake record");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private SDDto getViewerSDModel() {
        return SDDto.builder()
                .fileName("E2B_Decoded_" + StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.pdf")
                .build();
    }

    private SDDto getOriginSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }
}
