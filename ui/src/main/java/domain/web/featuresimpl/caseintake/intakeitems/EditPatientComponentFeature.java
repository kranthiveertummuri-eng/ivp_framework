package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;

import java.util.Objects;

public class EditPatientComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final PatientComponentModel patientComponentModel;
    private IIntakeItemRecordPage page;

    public EditPatientComponentFeature(InboxComponentModel model, PatientComponentModel patientComponentModel) {
        this.model = model;
        this.patientComponentModel = patientComponentModel;
    }

    public EditPatientComponentFeature(PatientComponentModel patientComponentModel) {
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
        if(Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }else
            page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        page.getPatientComponent().editRow()
                .fillPatientFields(patientComponentModel)
                .clickSaveButton();
    }
}
