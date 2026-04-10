package web.Chromium.Intake.dcde.ELEM_167051;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelNotDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.StorageFileName.PVI_MULTICASE_CHECK_4;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;

public class ELEM_167051 extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-167051")})
    @Test(groups = {"ELEM-167051", "English", "Regression", "Formal", "Smoke", "V8.1"},
            description = "DCDE | Custom setting | 'DCDE' -> On/True | Case is created automatically into intake -> CT Algo")
    public void ELEM_167051() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviAutoCaseForm(PVI_MULTICASE_CHECK_4);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyInboxHeaderFeature(getExpectedInboxModel())).trigger();
        add(new VerifyIntakeHeaderFeature(getIntake())).trigger();
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
    }

    private InboxComponentModel getIntake() {
        return InboxComponentModel.builder()
                .itemStatus(NEW_CASE_CREATED)
                .id(inboxItemModel.getId()).build();
    }

    private InboxComponentModel getExpectedInboxModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.ACCEPTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build()
                .editOf(inboxItemModel);
    }
}