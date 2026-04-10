package domain.web.featuresimpl.caseintake.intakeitems;

import compute.ComputeAPI;
import data.models.box.InboxStatusUpdateConfigModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.io.File;

import static repository.RecordRepository.getTemplateBoxRepository;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UpdateIntakeStatusViaComputeAPIFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxStatusUpdateConfigModel intakeStatusConfigModel;
    private IIntakeItemRecordPage page;

    public UpdateIntakeStatusViaComputeAPIFeature(InboxStatusUpdateConfigModel intakeStatusConfigModel) {
        this.intakeStatusConfigModel = intakeStatusConfigModel;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
            File inputJsonFile=getTemplateBoxRepository().getIntakeStatusUpdatedFile(intakeStatusConfigModel);
            new ComputeAPI().updateIntakeStatus(inputJsonFile);
            waitForHTML();
            waitForSpinnerToDisappear();
            page.recordPageHeader().verifyIntakeStatus(intakeStatusConfigModel.getStatus());
    }
}