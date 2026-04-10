package web.caseintake.intakeitems.ELEM_67103;

import data.dto.CaseErrorWarningDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseErrorComponentValidationRulesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseSeriosnessWarningFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventSeriosnessWarningFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.CaseErrors.CASE_SERIOSNESS_CRITERIA;
import static data.enums.caseintake.CaseErrors.EVENT_SERIOSNESS_CRITERIA;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyRemovingSeriosnessCriteriaFromEventEmailTest extends CIBaseWebTest {

    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-78398")})
    @Description("Intake item created from Inbox (Email channel) -> Intake has the Event record without any " +
            "seriousness criteria -> Warning message 'Please select seriousness criteria' should not be displayed")
    @Test
    public void verifyRemovingSeriosnessCriteriaFromEventEmailTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedTakedaModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyEventSeriosnessWarningFeature(inbox, false))
                .add(new VerifyCaseSeriosnessWarningFeature(inbox, false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(inbox, List.of(getEventSeriosnessModel(), getCaseSeriosnessModel()), false))
                .trigger();
    }

    private SDDto getExtractedTakedaModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private CaseErrorWarningDto getEventSeriosnessModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(EVENT_SERIOSNESS_CRITERIA.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseSeriosnessModel() {
        return CaseErrorWarningDto.builder()
                .section("Case")
                .message(CASE_SERIOSNESS_CRITERIA.getName())
                .build();
    }
}