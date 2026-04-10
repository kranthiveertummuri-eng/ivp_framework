package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.DuplicateSearchScreenDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IDuplicateSearchComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.Objects;

public class VerifyDuplicateSearchFieldsDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private DuplicateSearchScreenDto duplicateSearchScreenDTO;
    private IDuplicateSearchComponent duplicateSearchComponent;
    private IIntakeItemRecordPage page = UnifiedPageFactory.getWrappedIntakeItemRecord();

    public VerifyDuplicateSearchFieldsDisplayedFeature(DuplicateSearchScreenDto duplicateSearchScreenDTO) {
        this.duplicateSearchScreenDTO = duplicateSearchScreenDTO;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        duplicateSearchComponent = page.getDuplicateSearchComponent();
        if (Objects.nonNull(duplicateSearchScreenDTO.getOrganizationInstitution()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getOrganizationInstitution());
        if (Objects.nonNull(duplicateSearchScreenDTO.getInstitutionID()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getInstitutionID());
        if (Objects.nonNull(duplicateSearchScreenDTO.getAuthor()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getAuthor());
        if (Objects.nonNull(duplicateSearchScreenDTO.getTitle()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getTitle());
        if (Objects.nonNull(duplicateSearchScreenDTO.getJournal()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getJournal());
        if (Objects.nonNull(duplicateSearchScreenDTO.getYear()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getYear());
        if (Objects.nonNull(duplicateSearchScreenDTO.getVolume()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getVolume());
        if (Objects.nonNull(duplicateSearchScreenDTO.getDigitalObjectIdentifier()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getDigitalObjectIdentifier());
        if (Objects.nonNull(duplicateSearchScreenDTO.getPages()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getPages());
        if (Objects.nonNull(duplicateSearchScreenDTO.getCaseNumber()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getCaseNumber());
        if (Objects.nonNull(duplicateSearchScreenDTO.getReferenceID()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getReferenceID());
        if (Objects.nonNull(duplicateSearchScreenDTO.getReferenceType()))
            duplicateSearchComponent.verifyFieldLabelPresent(duplicateSearchScreenDTO.getReferenceType());
    }
}