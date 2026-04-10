package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.DuplicateSearchScreenDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IDuplicateSearchComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.Objects;

public class VerifyDuplicateSearchFieldsNotDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private DuplicateSearchScreenDto duplicateSearchScreenDTO;
    private IDuplicateSearchComponent duplicateSearchComponent;
    private IIntakeItemRecordPage page = UnifiedPageFactory.getWrappedIntakeItemRecord();

    public VerifyDuplicateSearchFieldsNotDisplayedFeature(DuplicateSearchScreenDto duplicateSearchScreenDTO) {
        this.duplicateSearchScreenDTO = duplicateSearchScreenDTO;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        duplicateSearchComponent = page.getDuplicateSearchComponent();
        if (Objects.nonNull(duplicateSearchScreenDTO.getOrganizationInstitution()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getOrganizationInstitution());
        if (Objects.nonNull(duplicateSearchScreenDTO.getInstitutionID()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getInstitutionID());
        if (Objects.nonNull(duplicateSearchScreenDTO.getAuthor()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getAuthor());
        if (Objects.nonNull(duplicateSearchScreenDTO.getTitle()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getTitle());
        if (Objects.nonNull(duplicateSearchScreenDTO.getJournal()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getJournal());
        if (Objects.nonNull(duplicateSearchScreenDTO.getYear()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getYear());
        if (Objects.nonNull(duplicateSearchScreenDTO.getVolume()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getVolume());
        if (Objects.nonNull(duplicateSearchScreenDTO.getDigitalObjectIdentifier()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getDigitalObjectIdentifier());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPages()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getPages());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCaseNumber()))
            duplicateSearchComponent.verifyFieldLabelNotPresent(duplicateSearchScreenDTO.getCaseNumber());
    }
}