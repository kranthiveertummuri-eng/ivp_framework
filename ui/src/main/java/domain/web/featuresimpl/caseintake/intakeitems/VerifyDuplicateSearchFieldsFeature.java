package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.DuplicateSearchScreenDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IDuplicateSearchComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyDuplicateSearchFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final DuplicateSearchScreenDto duplicateSearchScreenDTO;
    private IIntakeItemRecordPage page;
    private IDuplicateSearchComponent duplicateSearchComponent;

    public VerifyDuplicateSearchFieldsFeature(InboxComponentModel model, DuplicateSearchScreenDto duplicateSearchScreenDTO) {
        this.model = model;
        this.duplicateSearchScreenDTO = duplicateSearchScreenDTO;
    }

    public VerifyDuplicateSearchFieldsFeature(DuplicateSearchScreenDto duplicateSearchScreenDTO) {
        this.duplicateSearchScreenDTO = duplicateSearchScreenDTO;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        } else {
            page = UnifiedPageFactory.getWrappedIntakeItemRecord();
        }
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent()
                .clickOnDuplicateSearch()
                .isDuplicateSearchComponentDisplayed()
                .clickSearchBtn();
        UnifiedPageFactory.getDuplicateSearchPage()
                .clickHotkeyToExpandCollapseSearchResults();
        waitForHTML();

        duplicateSearchComponent = page.getDuplicateSearchComponent();
        if (Objects.nonNull(duplicateSearchScreenDTO.getReporterFirstName()))
            duplicateSearchComponent.verifyReporterFirstNameFilled(duplicateSearchScreenDTO.getReporterFirstName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getReporterLastName()))
            duplicateSearchComponent.verifyReporterLastNameFilled(duplicateSearchScreenDTO.getReporterLastName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCountry()))
            duplicateSearchComponent.verifyReporterCountryFilled(duplicateSearchScreenDTO.getCountry());
        if (Objects.nonNull(duplicateSearchScreenDTO.getEventAsReported()))
            duplicateSearchComponent.verifyEventAsReportedFilled(duplicateSearchScreenDTO.getEventAsReported());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPt()))
            duplicateSearchComponent.verifyPTFilled(duplicateSearchScreenDTO.getPt());
        if (Objects.nonNull(duplicateSearchScreenDTO.getProductName()))
            duplicateSearchComponent.verifyProductNameFilled(duplicateSearchScreenDTO.getProductName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getGenericName()))
            duplicateSearchComponent.verifyGenericNameFilled(duplicateSearchScreenDTO.getGenericName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCaseCategory()))
            duplicateSearchComponent.verifyCaseCategoryFilled(duplicateSearchScreenDTO.getCaseCategory());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCaseType()))
            duplicateSearchComponent.verifyCaseTypeFilled(duplicateSearchScreenDTO.getCaseType());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCountryOfIncidence()))
            duplicateSearchComponent.verifyCountryOfIncidenceFilled(duplicateSearchScreenDTO.getCountryOfIncidence());
        if (Objects.nonNull(duplicateSearchScreenDTO.getLocalReceiptDate()))
            duplicateSearchComponent.verifyLocalReceiptDateFilled(duplicateSearchScreenDTO.getLocalReceiptDate());
        if (Objects.nonNull(duplicateSearchScreenDTO.getWorkflowStatus()))
            duplicateSearchComponent.verifyWorkflowStatusFilled(duplicateSearchScreenDTO.getWorkflowStatus());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientFirstName()))
            duplicateSearchComponent.verifyPatientFirstNameFilled(duplicateSearchScreenDTO.getPatientFirstName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientLastName()))
            duplicateSearchComponent.verifyPatientLastNameFilled(duplicateSearchScreenDTO.getPatientLastName());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientInitials()))
            duplicateSearchComponent.verifyPatientInitialsFilled(duplicateSearchScreenDTO.getPatientInitials());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientDateOfBirth()))
            duplicateSearchComponent.verifyPatientDateOfBirthFilled(duplicateSearchScreenDTO.getPatientDateOfBirth());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientAgeAtOnset()))
            duplicateSearchComponent.verifyPatientAgeAtOnsetFilled(duplicateSearchScreenDTO.getPatientAgeAtOnset());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientAgeAtOnsetUnit()))
            duplicateSearchComponent.verifyPatientAgeAtOnsetUnitFilled(duplicateSearchScreenDTO.getPatientAgeAtOnsetUnit());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientGender()))
            duplicateSearchComponent.verifyPatientGenderFilled(duplicateSearchScreenDTO.getPatientGender());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPatientSubjectID()))
            duplicateSearchComponent.verifyPatientSubjectIDFilled(duplicateSearchScreenDTO.getPatientSubjectID());
        if (Objects.nonNull(duplicateSearchScreenDTO.getEventStartDate()))
            duplicateSearchComponent.verifyEventStartDateFilled(duplicateSearchScreenDTO.getEventStartDate());
        if (Objects.nonNull(duplicateSearchScreenDTO.getStudyProtocolID()))
            duplicateSearchComponent.verifyStudyProtocolIDFilled(duplicateSearchScreenDTO.getStudyProtocolID());
        if (Objects.nonNull(duplicateSearchScreenDTO.getReferenceType()))
            duplicateSearchComponent.verifyReferenceTypeFilled(duplicateSearchScreenDTO.getReferenceType());
        if (Objects.nonNull(duplicateSearchScreenDTO.getReferenceID()))
            duplicateSearchComponent.verifyReferenceIDFilled(duplicateSearchScreenDTO.getReferenceID());
    }
}