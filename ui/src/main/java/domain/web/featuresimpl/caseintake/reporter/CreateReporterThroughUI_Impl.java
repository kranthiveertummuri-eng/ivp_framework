package domain.web.featuresimpl.caseintake.reporter;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ReportersComponentModel;

import java.util.Objects;

public class CreateReporterThroughUI_Impl implements Feature {

    private ReportersComponentModel reportersComponentModel;

    public CreateReporterThroughUI_Impl(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IReporterFullViewEdit reporterFullViewEdit = UnifiedPageFactory.getReporterFullViewEdit();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter();

        if (reportersComponentModel.getTitle() != null) {
            if (Objects.nonNull(reportersComponentModel.getTitleNullFlavor()) && reportersComponentModel.getTitleNullFlavor()) {
                reporterFullViewEdit.selectTitleSaluationNFValue(reportersComponentModel.getTitle());
            } else {
                reporterFullViewEdit.enterTitleSalutation(reportersComponentModel.getTitle());
            }
        }
        if (reportersComponentModel.getFirstName() != null) {
            if (Objects.nonNull(reportersComponentModel.getFirstNameNullFlavor()) && reportersComponentModel.getFirstNameNullFlavor()) {
                reporterFullViewEdit.selectFirstNameNFValue(reportersComponentModel.getFirstName());
            } else {
                reporterFullViewEdit.enterFirstName(reportersComponentModel.getFirstName());
            }
        }
        if (reportersComponentModel.getMiddleName() != null) {
            if (Objects.nonNull(reportersComponentModel.getMiddleNameNullFlavor()) && reportersComponentModel.getMiddleNameNullFlavor()) {
                reporterFullViewEdit.selectMiddleNameNFValue(reportersComponentModel.getMiddleName());
            } else {
                reporterFullViewEdit.enterMiddleName(reportersComponentModel.getMiddleName());
            }
        }
        if (reportersComponentModel.getLastName() != null) {
            if (Objects.nonNull(reportersComponentModel.getLastNameNullFlavor()) && reportersComponentModel.getLastNameNullFlavor()) {
                reporterFullViewEdit.selectLastNameNFValue(reportersComponentModel.getLastName());
            } else {
                reporterFullViewEdit.enterLastName(reportersComponentModel.getLastName());
            }
        }

        reporterFullViewEdit
                .clickSave();
    }
}

