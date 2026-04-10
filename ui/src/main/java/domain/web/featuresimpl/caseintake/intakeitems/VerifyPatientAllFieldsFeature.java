package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullView;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;

import java.util.Objects;

public class VerifyPatientAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private InboxComponentModel model;
    private final PatientComponentModel patientComponentModel;
    private IIntakeItemRecordPage page;

    public VerifyPatientAllFieldsFeature(InboxComponentModel model, PatientComponentModel patientComponentModel) {
        this.model = model;
        this.patientComponentModel = patientComponentModel;
    }

    public VerifyPatientAllFieldsFeature(PatientComponentModel patientComponentModel) {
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
        IPatientFullView iPatientFullView = page.getPatientComponent().clickPatientLink();
        if (Objects.nonNull(patientComponentModel.getAge()))
            iPatientFullView.verifyAge(patientComponentModel.getAge());

        if (Objects.nonNull(patientComponentModel.getInitials()))
            iPatientFullView.verifyInitial(patientComponentModel.getInitials());

        if(Objects.nonNull(patientComponentModel.getFirstName()))
            iPatientFullView.verifyFirstName(patientComponentModel.getFirstName());

        if(Objects.nonNull(patientComponentModel.getMiddleName()))
            iPatientFullView.verifyMiddleName(patientComponentModel.getMiddleName());

        if(Objects.nonNull(patientComponentModel.getLastName()))
            iPatientFullView.verifyLastName(patientComponentModel.getLastName());

        if(Objects.nonNull(patientComponentModel.getStreetAddress()))
            iPatientFullView.verifyStreetAddress(patientComponentModel.getStreetAddress());

        if(Objects.nonNull(patientComponentModel.getCity()))
            iPatientFullView.verifyCity(patientComponentModel.getCity());

        if(Objects.nonNull(patientComponentModel.getCounty()))
            iPatientFullView.verifyCounty(patientComponentModel.getCounty());

        if(Objects.nonNull(patientComponentModel.getCountry()))
            iPatientFullView.verifyCountry(patientComponentModel.getCountry().getLabelLocalized());

        if(Objects.nonNull(patientComponentModel.getCountryString()))
            iPatientFullView.verifyCountry(patientComponentModel.getCountryString());

        if(Objects.nonNull(patientComponentModel.getStateOrProvince()))
            iPatientFullView.verifyStateOrProvince(patientComponentModel.getStateOrProvince());

        if(Objects.nonNull(patientComponentModel.getPostalCode()))
            iPatientFullView.verifyPostalCode(patientComponentModel.getPostalCode());

        if(Objects.nonNull(patientComponentModel.getPhoneNumber()))
            iPatientFullView.verifyPhoneNumber(patientComponentModel.getPhoneNumber());

        if(Objects.nonNull(patientComponentModel.getEmailAddress()))
            iPatientFullView.verifyEmailAddress(patientComponentModel.getEmailAddress());

        if (Objects.nonNull(patientComponentModel.getUnit()))
            iPatientFullView.verifyAgeUnit(patientComponentModel.getUnit());

        if (Objects.nonNull(patientComponentModel.getGender()))
            iPatientFullView.verifyGender(patientComponentModel.getGender());

        if (Objects.nonNull(patientComponentModel.getDateOfBirth()))
            iPatientFullView.verifyDateOfBirth(patientComponentModel.getDateOfBirth());

        if (Objects.nonNull(patientComponentModel.getPatientSubjectId()))
            iPatientFullView.verifyPatientSubjectId(patientComponentModel.getPatientSubjectId());

        if (Objects.nonNull(patientComponentModel.getLastMenstrualPeriod()))
            iPatientFullView.verifyLMPDate(patientComponentModel.getLastMenstrualPeriod());

        if (Objects.nonNull(patientComponentModel.getGestation()))
            iPatientFullView.verifyGestationPeriod(patientComponentModel.getGestation());

        if (Objects.nonNull(patientComponentModel.getGestationUnit()))
            iPatientFullView.verifyGestationPeriodUnit(patientComponentModel.getGestationUnit());

        if (Objects.nonNull(patientComponentModel.getHeight()))
            iPatientFullView.verifyHeight(patientComponentModel.getHeight());

        if (Objects.nonNull(patientComponentModel.getWeight()))
            iPatientFullView.verifyWeight(patientComponentModel.getWeight());

        if (Objects.nonNull(patientComponentModel.getPatientComment()))
            iPatientFullView.verifyPatientComment(patientComponentModel.getPatientComment());

        if (Objects.nonNull(patientComponentModel.getGenderIdentification()))
            iPatientFullView.verifyGenderIdentificationValue(patientComponentModel.getGenderIdentification());

        if (Objects.nonNull(patientComponentModel.getRaceNullFlavor()))
            iPatientFullView.verifyRaceNullFlavorValue(patientComponentModel.getRaceNullFlavor());

        if (Objects.nonNull(patientComponentModel.getEthnicityNullFlavor()))
            iPatientFullView.verifyEthnicityNullFlavorValue(patientComponentModel.getEthnicityNullFlavor());

        new GlobalHeader().closeActiveSubtabForCI();
    }
}
