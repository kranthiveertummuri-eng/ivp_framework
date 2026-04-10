package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.MedicalHistoryComponentModel;

import java.util.List;
import java.util.Objects;

public class VerifyPatientMedicalHistoryAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<MedicalHistoryComponentModel> medicalHistoryComponentModels;
    private IIntakeItemRecordPage page;

    public VerifyPatientMedicalHistoryAllFieldsFeature(InboxComponentModel model, List<MedicalHistoryComponentModel> medicalHistoryComponentModels) {
        this.model = model;
        this.medicalHistoryComponentModels = medicalHistoryComponentModels;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        medicalHistoryComponentModels.forEach(model -> {
            IMedicalHistoryFullView iMedicalHistoryFullView = page.getPatientMedicalHistoryComponent().openRecord(model.getConditionAsReported());
            if (Objects.nonNull(model.getConditionAsReported()))
                iMedicalHistoryFullView.verifyConditionAsReported(model.getConditionAsReported());
            if (Objects.nonNull(model.getContinuing()))
                iMedicalHistoryFullView.verifyContinuing(model.getContinuing());
            if (Objects.nonNull(model.getComments()))
                iMedicalHistoryFullView.verifyComments(model.getComments());
            if (Objects.nonNull(model.getStartDate()))
                iMedicalHistoryFullView.verifyStartDate(model.getStartDate());
            if (Objects.nonNull(model.getEndDate()))
                iMedicalHistoryFullView.verifyEndDate(model.getEndDate());
            iMedicalHistoryFullView.closeRecordTab();
        });
    }
}
