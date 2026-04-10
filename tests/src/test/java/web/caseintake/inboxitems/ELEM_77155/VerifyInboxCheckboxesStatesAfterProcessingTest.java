package web.caseintake.inboxitems.ELEM_77155;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.SPANISH_CIOMS;
import static data.picklists.CountrySnowflake.ES;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyInboxCheckboxesStatesAfterProcessingTest extends CIBaseWebTest {

    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-77748")})
    @Description("Inbox record created via Email channel -> SD has disabled and selected checkboxes " +
            "of 'Is Translation' and 'Send for Processing' columns during processing")
    @Test(groups = {"ELEM-77748", "SmokeV7"})
    public void verifyInboxCheckboxesStatesAfterProcessingTest() {
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(SPANISH_CIOMS);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inboxItemModel, List.of(FileUtil.getFileFromEmailAttachmentsByName(SPANISH_CIOMS))))
                .add(new SendDocumentForProcessingAndTranslatingFeature(inboxItemModel, getSdModel()))
                .add(new ClassifySpanishDocumentInEphesoftFrameFeature(inboxItemModel))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new FillCaseOverviewComponentFeature(inboxItemModel, getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .trigger();
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .translateLanguage("Spanish (Spain)")
                .build()
                .editOf(sdDto);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(ES)
                .build();
    }
}
