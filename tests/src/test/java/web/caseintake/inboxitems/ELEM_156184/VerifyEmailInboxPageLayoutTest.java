package web.caseintake.inboxitems.ELEM_156184;

import data.constans.UIStrings;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.GERMAN_TRANSLATED;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyEmailInboxPageLayoutTest extends CIBaseWebTest {
    InboxComponentModel inbox;
    SDDto sdDto;
    File germanSdDto;

    @TmsLinks({@TmsLink("ELEM-158321")})
    @Description("CI | Inbox | Email Form | Source Document | Verify Page layout of Source Document Component on Inbox Landing Page")
    @Test(groups = {"ELEM-158321", "SmokeV8", "Regression"})
    public void verifyEmailInboxPageLayoutTest() {
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        germanSdDto = FileUtil.getFileFromEmailAttachmentsByName(GERMAN_TRANSLATED);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifySDTableColumnsFeature(inbox, sdDto, getColumns()))
                .add(new VerifyEmailInboxLandingPageFeature(inbox, getSDModel()))
                .add(new UploadUniqueFileFeature(inbox, List.of(germanSdDto)))
                .add(new ValidatingSendDocumentForProcessingFeature(getSDModel(), getGermanlSdModel(), getSelectSDColumns()))
                .add(new AcceptAllGroupsFeature(inbox, IN_PROGRESS))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inbox, UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(sdDto.getFileName())
                .build();
    }
    private SDDto getGermanlSdModel() {
        return SDDto.builder()
                .fileName(germanSdDto.getName())
                .translateLanguage("German")
                .build();
    }
    private List<String> getColumns() {
        return List.of(UIStrings.FILE_NAME,
                UIStrings.CREATED_DATE,
                UIStrings.DOCUMENT_STATUS);
    }
    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
    private List<String> getSelectSDColumns() {
        return List.of(UIStrings.FILE_NAME,
                UIStrings.TRANSLATE,
                UIStrings.CREATED_DATE,
                UIStrings.DOCUMENT_STATUS);
    }
}
