package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.R2_SINGLE_ICSR;
import static helpers.SOQLHelpers.isDocumentExist;
import static org.testng.Assert.assertTrue;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class CreateAs2R2InboxAndSingleICSRTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLink("8")
    @Description("R2 file processing and single ICSR verification")
    @Test
    public void createAs2R2InboxAndSingleICSRTest() {
        File file = getUniqueE2bR2Form(R2_SINGLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .trigger();

        assertTrue(isDocumentExist(getViewerSDModel().getFileName()), "ICSR report is not generated!");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }


    private SDDto getViewerSDModel() {
        return SDDto.builder()
                .fileName("E2B_Decoded_" + StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + ".pdf")
                .build();
    }
}
