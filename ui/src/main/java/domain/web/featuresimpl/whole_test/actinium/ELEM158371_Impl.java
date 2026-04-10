package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.SubstanceInformationTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;
import utils.JavaScriptFunction;

import java.util.List;

public class ELEM158371_Impl implements Feature {




    String substanceName = "AZ Covid19 Vaccine";

    public ELEM158371_Impl() {

    }
    String product;
    public ELEM158371_Impl(String product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .expandSubstanceInformation();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridSection(RelatedList.SUBSTANCE_INFORMATION.getText());

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyDeleteButtonShouldNotAvailableOnGrid(UIStrings.SUBSTANCE_NAME);

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyNewButtonShouldNotBeAvailableOnGrid(RelatedList.SUBSTANCE_INFORMATION.getText());

        JavaScriptFunction.waitForHTML();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridSortOrder(RelatedList.SUBSTANCE_INFORMATION.getText(), List.of(UIStrings.SUBSTANCE_NAME, UIStrings.STRENGTH, UIStrings.STRENGTH_UNIT_WITH_BRACKETS));

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.SUBSTANCE_NAME,substanceName);

        UnifiedPageFactory.getSubstanceInformationFullView()
                .verifySubstanceNameLabel()
                .verifyStrengthLabel()
                .verifyStrengthUnitLabel()
                .verifySubstanceTermIDVersionLabel()
                .verifySubstanceTermIDLabel()
                .clickOnSubstanceEditBtn()

                .verifyToolTip(SubstanceInformationTooltips.SUBSTANCE_NAME.getLabel(),SubstanceInformationTooltips.SUBSTANCE_NAME.getTootTip())
                .verifyToolTip(SubstanceInformationTooltips.STRENGTH.getLabel(),SubstanceInformationTooltips.STRENGTH.getTootTip())
                .verifyToolTip(SubstanceInformationTooltips.STRENGTHUNIT.getLabel(),SubstanceInformationTooltips.STRENGTHUNIT.getTootTip())
                .verifyToolTip(SubstanceInformationTooltips.SUBSTANCE_TERMID_VERSION.getLabel(), SubstanceInformationTooltips.SUBSTANCE_TERMID_VERSION.getTootTip())
                .verifyToolTip(SubstanceInformationTooltips.SUBSTANCE_TERMID.getLabel(),SubstanceInformationTooltips.SUBSTANCE_TERMID.getTootTip());




        UnifiedPageFactory.getSubstanceInformationEdit()
                .verifyFieldIsDisableSubstanceName()
                .verifyFieldIsDisableStrength()
                .verifyFieldIsDisableStrengthUnit()
                .verifySubstanceTermIdVersionMaxLength("10")
                .verifySubstanceTermIdMaxLength("100")
        ;




    }
}
