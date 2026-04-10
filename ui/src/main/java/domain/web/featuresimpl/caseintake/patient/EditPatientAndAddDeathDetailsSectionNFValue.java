package domain.web.featuresimpl.caseintake.patient;

import data.models.caseintake.PatientComponentModel;
import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static db.labels.UiSheetLabelsFromSnowflake_D_L.DATE_OF_DEATH__PATIENT__DEATH_DETAILS;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.WAS_AN_AUTOPSY_PERFORMED__PATIENT__DEATH_DETAILS;

public class EditPatientAndAddDeathDetailsSectionNFValue implements Feature {
    private final PatientComponentModel patientModel;
    private List<String> wasAutopsyPerformedNFValues;
    private List<String> dateOfDeathNFValues;
    public EditPatientAndAddDeathDetailsSectionNFValue(PatientComponentModel patientModel) {
        this.patientModel = patientModel;
    }


    @Override
    public void init() {
    }
    @Override
    public void execute() {
        wasAutopsyPerformedNFValues= List.of(NF.ASKU.getText(),NF.NASK.getText(),NF.UNK.getText());
        dateOfDeathNFValues= List.of(NF.MASKED.getText(),NF.ASKU.getText(),NF.NASK.getText());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickPatientEditIcon(patientModel.getInitials())
                .expandDeathDetailsSection()
                .verifyAndSelectNFValues(WAS_AN_AUTOPSY_PERFORMED__PATIENT__DEATH_DETAILS.getLocalizedLabel(),wasAutopsyPerformedNFValues,
                        patientModel.getWasAnAutopsyPerformedNullFlavor())
                .verifyAndSelectNFValues(DATE_OF_DEATH__PATIENT__DEATH_DETAILS.getLocalizedLabel(),dateOfDeathNFValues,
                        patientModel.getDateOfDeathNullFlavor())
                .clickSaveButton();



    }
}
