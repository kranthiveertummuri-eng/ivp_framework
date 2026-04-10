package domain.web.featuresimpl.technetium.V_8_1;

import data.constans.UIStrings;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;


public class ELEM_156470_VerifyProductSubstanceAndNamePartFieldsImpl implements Feature {

    private final String productName;
    private final String namePartInventedName;
    private final String namePartScientificName;
    private final String namePartTrademarkName;
    private final String namePartStrengthName;
    private final String namePartFormName;
    private final String namePartContainerName;
    private final String namePartDeviceName;
    private final String namePartIntendedUseName;
    private final String substanceName;
    private final String substanceTermId;
    private final String substanceTermIdVersion;


    public ELEM_156470_VerifyProductSubstanceAndNamePartFieldsImpl(String productName, String namePartInventedName, String namePartScientificName, String namePartTrademarkName, String namePartStrengthName, String namePartFormName, String namePartContainerName, String namePartDeviceName, String namePartIntendedUseName, String substanceName, String substanceTermId, String substanceTermIdVersion) {
        this.productName=productName;
        this.namePartInventedName=namePartInventedName;
        this.namePartScientificName=namePartScientificName;
        this.namePartTrademarkName=namePartTrademarkName;
        this.namePartStrengthName=namePartStrengthName;
        this.namePartFormName=namePartFormName;
        this.namePartContainerName=namePartContainerName;
        this.namePartDeviceName=namePartDeviceName;
        this.namePartIntendedUseName=namePartIntendedUseName;
        this.substanceName=substanceName;
        this.substanceTermId=substanceTermId;
        this.substanceTermIdVersion=substanceTermIdVersion;
    }
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productName)
                .verifyNamePartInventedName(namePartInventedName)
                .verifyNamePartScientificName(namePartScientificName)
                .verifyNamePartTrademarkName(namePartTrademarkName)
                .verifyNamePartStrengthName(namePartStrengthName)
                .verifyNamePartFormName(namePartFormName)
                .verifyNamePartContainerName(namePartContainerName)
                .verifyNamePartDeviceName(namePartDeviceName)
                .verifyNamePartIntendedUseName(namePartIntendedUseName)
                .expandSubstanceInformation();
        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.SUBSTANCE_NAME,substanceName);
        JavaScriptFunction.waitForHTML();
        UnifiedPageFactory.getSubstanceInformationFullView()
                .verifySubstanceTermIDValue(substanceTermId)
                .verifySubstanceTermIDVersionValue(substanceTermIdVersion);
    }
}
