package web.caseintake.intakeitems.ELEM_62171;

import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeUploadedDocumentStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDisabledEditJustificationSDModalWindowFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInvalidSDWithoutTableFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyMarkingExtractedDocumentStatusUploadedInboxEmailTest extends CIBaseWebTest {

    SDDto sdDto;
    private final static String REASON = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-61308"), @TmsLink("ELEM-64680")})
    @Description("To mark uploaded file via Email (status = Extracted) as Invalid (Valid) and hide (make visible) it on Attachment section")
    @Test
    public void verifyMarkingExtractedDocumentStatusUploadedInboxEmailTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getUsername()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedTakedaModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ChangeUploadedDocumentStatusFeature(inbox, getIntakeTakedaModel(), true, getOtherModel()))
                .add(new VerifyInvalidSDWithoutTableFeature(inbox, getIntakeTakedaModel(), getOtherModel()))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyDisabledEditJustificationSDModalWindowFeature(inbox, getIntakeTakedaModel(), getOtherModel()))
                .trigger();
    }

    private InvalidSDJustificationDto getOtherModel() {
        return InvalidSDJustificationDto.builder()
                .other(REASON)
                .build();
    }

    private SDDto getExtractedTakedaModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private SDDto getIntakeTakedaModel() {
        return SDDto.builder()
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}