package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IDuplicateSearchComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.dto.DuplicateSearchScreenDto;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class FillDuplicateSearchFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final DuplicateSearchScreenDto duplicateSearchScreenModel;
    private IIntakeItemRecordPage page;
    private IDuplicateSearchComponent duplicateSearchComponent;

    public FillDuplicateSearchFieldsFeature(InboxComponentModel model, DuplicateSearchScreenDto duplicateSearchScreenDTO) {
        this.model = model;
        this.duplicateSearchScreenModel = duplicateSearchScreenDTO;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        duplicateSearchComponent = page.getDuplicateSearchComponent();
        duplicateSearchComponent.checkSimpleSearch();
        if (Objects.nonNull(duplicateSearchScreenModel.getReporterFirstName()))
            duplicateSearchComponent.fillReporterFirstName(duplicateSearchScreenModel.getReporterFirstName());
    }
}