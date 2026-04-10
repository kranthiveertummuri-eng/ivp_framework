package domain.web.featuresimpl.caseintake.intakeitems;

import compute.ComputeAPI;
import data.enums.caseintake.ItemsCategory;
import data.models.box.InboxStatusUpdateConfigModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;
import java.util.Calendar;
import java.util.Random;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;
import static helpers.EnvironmentHelper.ENV;
import static repository.RecordRepository.getTemplateBoxRepository;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CreateNewCaseFromIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private final String formattedNumber = String.format("%07d", new Random().nextInt(10000000));

    public CreateNewCaseFromIntakeFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.recordPageHeader().createNewCase();

        createNewCaseOverlay.isPopupOpen()
                .verifyYesBtnDisplayed()
                .isNoBtnDisplayed()
                .clickYes();

        if (createNewCaseOverlay.isProceedAnyWayBtnDisplayed()) {
            createNewCaseOverlay.proceedAnyway();
        }
        if(ENV.getCIOnly()){
            File inputJsonFile=getTemplateBoxRepository().getIntakeStatusUpdatedFile(getIntakeStatusConfigModel());
            waitForHTML();
            waitForSpinnerToDisappear();
            page.recordPageHeader().verifyIntakeStatus(PENDING_AS_INITIAL);
            new ComputeAPI().updateIntakeStatus(inputJsonFile);
            page.recordPageHeader().verifyIntakeStatus(NEW_CASE_CREATED);
        }
        else {
            page.recordPageHeader().verifyIntakeStatus(NEW_CASE_CREATED);
        }
        page.recordPageHeader().verifyCaseNumberFilled();
    }
    private InboxStatusUpdateConfigModel getIntakeStatusConfigModel() {
        String intakeNumber;
        if(model.getIntakeItem()==null){
            intakeNumber = new IntakeRecordBaseFeature().getIntakeByInbox(model).getIntakeItem();
        }
        else {
            intakeNumber=model.getIntakeItem();
        }
        return InboxStatusUpdateConfigModel.builder()
                .intakeNumber(intakeNumber)
                .safetySystemCaseId(Calendar.getInstance().get(Calendar.YEAR) + "IQVIA" + formattedNumber)
                .status(NEW_CASE_CREATED)
                .actionTaken("New Case")
                .errorDescription("")
                .payloadType("CaseData")
                .build();
    }
}