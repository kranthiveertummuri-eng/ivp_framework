package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyCaseErrorComponentValidationRulesFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<CaseErrorWarningDto> caseErrorModelList;
    private IIntakeItemRecordPage page;
    private boolean isErrorDisplayed;


    public VerifyCaseErrorComponentValidationRulesFeature(InboxComponentModel model, List<CaseErrorWarningDto> caseErrorModelList, boolean isErrorDisplayed) {
        this.model = model;
        this.caseErrorModelList = caseErrorModelList;
        this.isErrorDisplayed = isErrorDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        CaseErrorTableFeature errorComponent = new CaseErrorTableFeature(caseErrorModelList.get(0));
        boolean useGeneralComponent = false;

        if (errorComponent.isViewAllPresent()) {
            errorComponent.clickViewAllButton();
            useGeneralComponent = true;
        }
        boolean finalUseGeneralComponent = useGeneralComponent;
        caseErrorModelList.forEach(errorModel -> {
            CaseErrorTableFeature caseErrorComponent = new CaseErrorTableFeature(errorModel);
            if (finalUseGeneralComponent) {
                caseErrorComponent.verifyCaseErrorComponentIsDisplayed(isErrorDisplayed);
            } else {
                caseErrorComponent.verifyCaseErrorIsDisplayed(isErrorDisplayed);
            }
        });
        if (finalUseGeneralComponent) {
            page.closeLastWindow();
        }
    }
}