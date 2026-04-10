package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductHistoryComponentModel;

import java.util.List;
import java.util.Objects;

public class VerifyPatientProductHistoryAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<ProductHistoryComponentModel> productHistoryComponentModels;
    private IIntakeItemRecordPage page;

    public VerifyPatientProductHistoryAllFieldsFeature(InboxComponentModel model, List<ProductHistoryComponentModel> productHistoryComponentModels) {
        this.model = model;
        this.productHistoryComponentModels = productHistoryComponentModels;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        productHistoryComponentModels.forEach(model -> {
            IProductHistoryFullView iProductHistoryFullView = page.getPatientProductHistoryComponent().openRelatedRecord(model.getIndicationAsReported());
            if (Objects.nonNull(model.getProductNameAsReported()))
                iProductHistoryFullView.verifyProductNameAsReported(model.getProductNameAsReported());
            if (Objects.nonNull(model.getReactionAsReported()))
                iProductHistoryFullView.verifyReactionAsReported(model.getReactionAsReported());
            if (Objects.nonNull(model.getIndicationAsReported()))
                iProductHistoryFullView.verifyIndicationAsReported(model.getIndicationAsReported());
            if (Objects.nonNull(model.getStartDate()))
                iProductHistoryFullView.verifyStartDate(model.getStartDate());
            if (Objects.nonNull(model.getEndDate()))
                iProductHistoryFullView.verifyEndDate(model.getEndDate());
            iProductHistoryFullView.closeRecordTab();
        });
    }
}
