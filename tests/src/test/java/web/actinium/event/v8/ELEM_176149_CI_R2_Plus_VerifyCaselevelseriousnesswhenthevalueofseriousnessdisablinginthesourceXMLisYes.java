package web.actinium.event.v8;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.whole_test.actinium.Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.R2_PLUS_ELEM_176149;
import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;

public class ELEM_176149_CI_R2_Plus_VerifyCaselevelseriousnesswhenthevalueofseriousnessdisablinginthesourceXMLisYes extends CIBaseWebTest {

    List<String> labels = List.of(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__CASE_OVERVIEW__NA.getLocalizedLabel(),
            UiSheetLabelsFromSnowflake_D_L.DISABLING_INCAPACITATING__CASE_OVERVIEW__NA.getLocalizedLabel());


    InboxComponentModel inboxItemModel;

    @TmsLink("ELEM-176149")
    @Description("E2B | R2 PLUS | Verify Case level seriousness when the value of seriousness disabling in the source XML is Yes")
    @Test(groups = {"ELEM-176149", "Actinium", "Formal", "V8.2","V8"})

    public void ELEM_176149_CI_R2_Plus_VerifyCaselevelseriousnesswhenthevalueofseriousnessdisablinginthesourceXMLisYes() {
        File file = getUniqueE2bR2PlusForm(R2_PLUS_ELEM_176149);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1)).
                add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).
                add(new Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl(labels)).trigger();

    }
}
