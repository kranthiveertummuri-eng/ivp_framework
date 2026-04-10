package web.caseintake.intakeitems.ELEM_77405;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyGeneratedE2BReportIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.R2_MULTIPLE_ICSR;
import static org.testng.Assert.assertTrue;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyGeneratingE2BViewerIntakeTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-77995")})
    @Description("E2B Multiple ICSR reports -> Intake Item created with extracted XML and E2B Viewer PDF file " +
            "wasn't generated in Inbox -> User is able to generate E2B viewer from the Intake screen " +
            "(+ E2B viewer icon verification)")
    @Test(groups = {"Regression"})
    public void verifyGeneratingE2BViewerIntakeTest() {
        File file = getUniqueE2bR2Form(R2_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();

        Selenide.sleep(5000);
        InboxComponentModel getUpdatedIntakeModel = SOQLHelpers.getIntakeByFileName(getSDModel().getFileName());

        add(new ChangeOwnerFromIntakeRecordFeature(getUpdatedIntakeModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyGeneratedE2BReportIntakeFeature(getUpdatedIntakeModel, getOriginalSDModel()))
                .triggerWithoutLogin();

        assertTrue(SOQLHelpers.isDocumentExistByIntakeId(getUpdatedIntakeModel.getId(), getViewerSDModel().getFileName()),
                "E2B report is not attached to the Intake record");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private SDDto getOriginalSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }

    private SDDto getViewerSDModel() {
        return SDDto.builder()
                .fileName("E2B_Decoded_" + StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.pdf")
                .build();
    }

}
