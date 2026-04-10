package web.caseintake.inboxitems.ELEM_108377;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.*;
import static java.time.Duration.ofMinutes;
import static web.caseintake.helpers.InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem;

public class MultiplesSelectionOfSDTests extends CIBaseWebTest {
    private File htmlFile, docFile, jpgFile;
    @TmsLinks({@TmsLink("ELEM-117535")})
    @Description("CI | US BU | Source Group -> Add files ->Select Multiple files at a time -> Saved successfully")
    @Test(groups = {"ELEM-117535", "Regression", "SanityV7", "SmokeV7"})
    public void multiplesSelectionOfSDTests() {
        InboxComponentModel inbox = createRealGlobalEmailInboxItem();
        htmlFile = FileUtil.getDifferentExtensionFileByName(HTML_SAMPLE);
        docFile = FileUtil.getDifferentExtensionFileByName(DOC_SAMPLE);
        jpgFile = FileUtil.getDifferentExtensionFileByName(JPG_SAMPLE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, getSDModel2()))
                .add(new WaitForDesiredTimeToGetInboxProcessedFeature(inbox, getSDModel2(), ofMinutes(15)))
                .add(new AddMultipleDocumentsToSourceGroupFeature(inbox, GROUP1, 3))
                .add(new UploadUniqueFileFeature(inbox, getUploadedFiles()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new AddNewSourceGroupFeature(inbox))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .fileName(StorageFileName.CIOMS.getName())
                .build();
    }

    private List<File> getUploadedFiles() {
        return List.of(htmlFile, docFile, jpgFile);
    }
}
