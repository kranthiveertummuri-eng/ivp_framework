package web.caseintake.intakeitems.ELEM_75305;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAttachmentTypeFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class VerifyDocumentTypeDocumentWithoutBodyTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-77327")})
    @Description("AS2 (R3) Inbox item created with sample that has a document without a body -> Intake Item created " +
            "-> Review the type (E2B Attachments) of the attachment without a body in the Attachments section")
    @Test(groups = {"Smoke"})
    public void verifyDocumentTypeDocumentWithoutBodyTest() {
        File file = getUniqueE2bPviForm();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getExtractedModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new VerifyAttachmentTypeFeature(inboxItemModel, getHashSDModel()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    private SDDto getExtractedModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private SDDto getDocumentWithoutBodySDModel() {
        return SDDto.builder()
                .fileName("PVI-GB-2020-001003-0_noPII.pdf")
                .storageFileType("PDF")
                .build();
    }

    private HashMap<SDDto, String> getHashSDModel() {
        HashMap<SDDto, String> map = new HashMap<>();
        map.put(getDocumentWithoutBodySDModel(), "E2B Additional Documents");
        return map;
    }
}
