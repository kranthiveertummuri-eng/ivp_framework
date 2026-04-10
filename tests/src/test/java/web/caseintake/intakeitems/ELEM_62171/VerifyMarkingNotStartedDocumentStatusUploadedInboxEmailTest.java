package web.caseintake.intakeitems.ELEM_62171;

import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static data.picklists.CountrySnowflake.US;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyMarkingNotStartedDocumentStatusUploadedInboxEmailTest extends CIBaseWebTest {

    private final String JUSTIFICATION = RandomString.make(7);

    @TmsLinks({@TmsLink("ELEM-61304"), @TmsLink("ELEM-61306"), @TmsLink("ELEM-61881"),
            @TmsLink("ELEM-63857"), @TmsLink("ELEM-61303")})
    @Description("To mark uploaded file via Email (status = Not Started) as Invalid (Valid) and hide (make visible) it on Attachment section")
    @Test
    public void verifyMarkingNotStartedDocumentStatusUploadedInboxEmailTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxTakedaItem();
        SDDto sdDto = getSdModelByFileName(TAKEDA);

        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto.getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyDefaultDocumentValidityStatusFeature(inbox, sdDto))
                .add(new ChangeUploadedDocumentStatusFeature(inbox, sdDto, true, getNotRequiredModel()))
                .add(new VerifyInvalidSDWithoutTableFeature(inbox, sdDto, getNotRequiredModel()))
                .add(new ChangeUploadedDocumentStatusFeature(inbox, sdDto, false, getValidModel()))
                .add(new VerifyDocumentValidityStatusFeature(inbox, sdDto, getValidModel()))
                .add(new ChangeUploadedDocumentStatusFeature(inbox, sdDto, true, getOtherModel()))
                .add(new UploadOnIntakeUniqueFileFeature(inbox, getSdModel(), FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new FillCaseOverviewComponentFeature(inbox, CaseComponentModel.builder().countryOfIncidence(US).build()))
                .add(new CreateNewCaseFromIntakeFeature(inbox))
                .add(new VerifyDocumentValidityOfNewCaseFeature(inbox, sdDto, false, true))
                .add(new VerifyDocumentValidityOfNewCaseFeature(inbox, getSdModel(), true, true))
                .trigger();
    }

    private InvalidSDJustificationDto getOtherModel() {
        return InvalidSDJustificationDto.builder()
                .other(JUSTIFICATION)
                .build();
    }

    private InvalidSDJustificationDto getValidModel() {
        return InvalidSDJustificationDto.builder()
                .validJustification(JUSTIFICATION)
                .build();
    }

    private InvalidSDJustificationDto getNotRequiredModel() {
        return InvalidSDJustificationDto.builder()
                .notRequired(" ")
                .build();
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .fileName(CIOMS.getName())
                .build();
    }
}