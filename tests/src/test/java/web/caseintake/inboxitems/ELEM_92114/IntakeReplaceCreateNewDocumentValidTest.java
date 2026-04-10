package web.caseintake.inboxitems.ELEM_92114;

import domain.web.featuresimpl.caseintake.inboxrecord.CreateNewFileFromExistingIntakeMessageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ReplaceExistingFileIntakeMessageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDDetailsIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDefaultDocumentValidityStatusFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;

public class IntakeReplaceCreateNewDocumentValidTest extends CIBaseWebTest {

    private final static String WARNING = "Document with same name already exists. Do you wish to continue replacing the existing document?";

    @TmsLinks({@TmsLink("ELEM-92697")})
    @Description("CI | Intake | Channel -> Email OR Manual | Document Status -> Not Started | Document Validity -> Valid")
    @Test(enabled = false, groups = {"ELEM-92697", "V6", "SanityV7", "Intake"})
    public void intakeReplaceCreateNewDocumentValidTest() {
        InboxComponentModel inbox = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new UploadOnIntakeUniqueFileFeature(inbox, getSDModel(), FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))
                .add(new ReplaceExistingFileIntakeMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new CreateNewFileFromExistingIntakeMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new VerifySDDetailsIntakeFeature(inbox, getSDModel(), newSDModel()))
                .add(new VerifyDefaultDocumentValidityStatusFeature(inbox, getSDModel()))
                .add(new VerifyDefaultDocumentValidityStatusFeature(inbox, newSDModel()))
                .trigger();

        assertEquals(SOQLHelpers.getDocumentCountByIntakeID(inbox.getId()), 2, "Count of documents is wrong!");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .build();
    }

    private SDDto newSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.replace(TAKEDA.getName(), ".pdf", "_v2.pdf"))
                .build();
    }
}
