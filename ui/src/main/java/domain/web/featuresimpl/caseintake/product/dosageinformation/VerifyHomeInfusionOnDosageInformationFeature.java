package domain.web.featuresimpl.caseintake.product.dosageinformation;

import data.constans.UIStrings;
import data.picklists.YesNoUnknownNotApplicable;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyHomeInfusionOnDosageInformationFeature implements Feature {

    private final String productName;

    public VerifyHomeInfusionOnDosageInformationFeature(final String productName) {
        this.productName = productName;
    }

    private List<String> homeInfusion = List.of(YesNoUnknownNotApplicable.YES.getText(),
            YesNoUnknownNotApplicable.NO.getText(),
            YesNoUnknownNotApplicable.UNKNOWN.getText());

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productName)
                .clickNewDosageInformation()
                .verifyHomeInfusionPickListValue(homeInfusion)
                .selectHomeInfusionPickListValue(YesNoUnknownNotApplicable.YES.getText())
                .clickProdDosageSaveButton()
                .clickProdDosageGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyHomeInfusion(YesNoUnknownNotApplicable.YES.getText())
                .clickOnEditButtonFullView()
                .selectHomeInfusionPickListValue(YesNoUnknownNotApplicable.NO.getText())
                .clickProdDosageSaveButton()
                .clickProdDosageGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyHomeInfusion(YesNoUnknownNotApplicable.NO.getText());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI()
                .closeActiveSubtabForCI();
    }
}
