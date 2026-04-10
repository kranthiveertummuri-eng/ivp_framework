package web.caseintake.intakeitems.ELEM_67103;

import data.dto.CaseErrorWarningDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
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

import java.io.File;
import java.util.List;

import static data.enums.caseintake.CaseErrors.CASE_SERIOSNESS_CRITERIA;
import static data.enums.caseintake.CaseErrors.EVENT_SERIOSNESS_CRITERIA;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyRemovingSeriosnessCriteriaFromEventAS2Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-78399")})
    @Description("Intake item created from Inbox (AS2 gateway) -> Intake has the Event record without any " +
            "seriousness criteria -> Warning message 'Please select seriousness criteria' should not be displayed")
    @Test
    public void verifyRemovingSeriosnessCriteriaFromEventAS2Test() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyEventSeriosnessWarningFeature(inboxItemModel, false))
                .add(new VerifyCaseSeriosnessWarningFeature(inboxItemModel, false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(inboxItemModel, List.of(getEventSeriosnessModel(), getCaseSeriosnessModel()), false))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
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