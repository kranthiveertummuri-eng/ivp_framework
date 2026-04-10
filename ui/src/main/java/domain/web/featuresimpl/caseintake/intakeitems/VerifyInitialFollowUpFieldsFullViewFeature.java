package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IInitialFollowUpFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.DateUtil;

import java.util.Objects;

public class VerifyInitialFollowUpFieldsFullViewFeature extends IntakeRecordBaseFeature implements Feature {
    private final InitialFollowUpComponentModel initialFollowUpModel;
    private IIntakeItemRecordPage page;
    IInitialFollowUpFullView iInitialFollowUpFullView = UnifiedPageFactory.getInitialFollowUpFullView();


    public VerifyInitialFollowUpFieldsFullViewFeature(InitialFollowUpComponentModel initialFollowUpModel) {
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
        UnifiedPageFactory.getCaseDetailsPage().openInitialFollowUp(initialFollowUpModel.getInitialFollowUp().getText());
    }


    @Override
    public void execute() {
        if (Objects.nonNull(initialFollowUpModel.getInitialPartnerReceiptDateDate())) {
            iInitialFollowUpFullView.verifyInitialPartnerReceiptDateValue(DateUtil.convertLocalDateToStringFullDate(initialFollowUpModel.getInitialPartnerReceiptDateDate()));
        }
        if (Objects.nonNull(initialFollowUpModel.getLatestPartnerReceiptDateDate())) {
            iInitialFollowUpFullView.verifyLatestPartnerReceiptDateValue(DateUtil.convertLocalDateToStringFullDate(initialFollowUpModel.getLatestPartnerReceiptDateDate()));
        }
        if (Objects.nonNull(initialFollowUpModel.getLocalReceiptDate())) {
            iInitialFollowUpFullView.verifyLRD((initialFollowUpModel.getLocalReceiptDate()));
        }
        if (Objects.nonNull(initialFollowUpModel.getManufacturerReceiptDate())) {
            iInitialFollowUpFullView.verifyMRD((initialFollowUpModel.getManufacturerReceiptDate()));
        }
        if (Objects.nonNull(initialFollowUpModel.getCentralReceiptDate())) {
            iInitialFollowUpFullView.verifyCRD((initialFollowUpModel.getCentralReceiptDate()));
        }
        closeActiveSubtabForCP();
    }
}