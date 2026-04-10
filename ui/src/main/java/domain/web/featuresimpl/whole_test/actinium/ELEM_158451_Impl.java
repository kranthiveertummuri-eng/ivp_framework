package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.SubstanceInformationTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;
import utils.JavaScriptFunction;
import utils.UiStringUtils;

import static utils.TimeUtils.waitABit;

public class ELEM_158451_Impl implements Feature {
    private final String protocolId;
    private final String studyArmName;
    private final String studyProductName;
    private final String studyProductNameShort;
    private final String substanceName;
    private final String substanceTermId;
    private final String substanceTermIdVersion;


    public ELEM_158451_Impl(String protocolId, String studyArmName, String studyProductName, String substanceName, String substanceTermId, String substanceTermIdVersion) {
        this.protocolId = protocolId;
        this.studyArmName = studyArmName;
        this.studyProductName = studyProductName;
        this.studyProductNameShort = UiStringUtils.getShortProductNameFromFullProductName(studyProductName);
        this.substanceName = substanceName;
        this.substanceTermId = substanceTermId;
        this.substanceTermIdVersion = substanceTermIdVersion;

    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewStudy()
                .clickStudyBrowser()
                .enterProtocolInBrowser(protocolId)
                .clickInactiveStudiesToggleOn()
                .clickSearchButton()
                .selectStudyProduct(protocolId,studyArmName)
                .clickStudyBrowserSelectionBtn()
                .selectStudyProduct(studyProductName)
                .addProduct()
                .clickSaveButton()
                .clickOnProductInGrid(studyProductNameShort)
                .expandSubstanceInformation();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridSection(RelatedList.SUBSTANCE_INFORMATION.getText());

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyDeleteButtonShouldNotAvailableOnGrid(UIStrings.SUBSTANCE_NAME);

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyNewButtonShouldNotBeAvailableOnGrid(RelatedList.SUBSTANCE_INFORMATION.getText());

        JavaScriptFunction.waitForHTML();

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
                .enterSubstanceTermId(substanceTermId)
                .enterSubstanceTermIdVersion(substanceTermIdVersion)
                .clickOnSustanceSaveButton();

        JavaScriptFunction.waitForHTML(); waitABit();

        UnifiedPageFactory.getSubstanceInformationFullView()
                .verifySubstanceTermIDVersionLabel()
                .verifySubstanceTermIDLabel()
                .verifySubstanceTermIDValue(substanceTermId)
                .verifySubstanceTermIDVersionValue(substanceTermIdVersion);


    }
}