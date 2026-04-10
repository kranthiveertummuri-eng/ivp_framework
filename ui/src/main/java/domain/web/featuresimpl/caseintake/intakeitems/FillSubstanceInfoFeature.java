package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.models.caseintake.ParentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.Objects;

public class FillSubstanceInfoFeature extends IntakeRecordBaseFeature implements Feature {
    ParentComponentModel parentModel;
    private IIntakeItemRecordPage page;
    public FillSubstanceInfoFeature(ParentComponentModel parentModel) {
        this.parentModel = parentModel;
    }

    @Override
    public void init() {
         page= CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        page.getParentProductHistoryComponent().clickOnSubstanceInfoNewButton();
        UnifiedPageFactory.getProductHistorySubstanceInformationOverlay().verifyPopupOpen();
        fillProduct();
        Selenide.sleep(5000);
        UnifiedPageFactory.getProductHistorySubstanceInformationOverlay().save();
    }

    private void fillProduct() {
        if (Objects.nonNull(parentModel.getSubstanceName()))
            UnifiedPageFactory.getProductHistorySubstanceInformationOverlay()
                    .fillSubstanceName(parentModel.getSubstanceName());
        if (Objects.nonNull(parentModel.getStrength()))
            UnifiedPageFactory.getProductHistorySubstanceInformationOverlay()
                    .fillStrength(parentModel.getStrength());
        if (Objects.nonNull(parentModel.getStrengthUnit()))
            UnifiedPageFactory.getProductHistorySubstanceInformationOverlay()
                    .fillStrengthUnit(parentModel.getStrengthUnit());
        if (Objects.nonNull(parentModel.getSubstanceTermIDVersion()))
            UnifiedPageFactory.getProductHistorySubstanceInformationOverlay()
                    .fillSubstanceTermIDVersion(parentModel.getSubstanceTermIDVersion());
        if (Objects.nonNull(parentModel.getSubstanceTermID()))
            UnifiedPageFactory.getProductHistorySubstanceInformationOverlay()
                    .fillSubstanceTermID(parentModel.getSubstanceTermID());
    }
}