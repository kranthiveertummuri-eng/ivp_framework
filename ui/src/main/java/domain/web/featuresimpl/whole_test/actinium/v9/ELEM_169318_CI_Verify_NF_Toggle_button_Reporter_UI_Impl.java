package domain.web.featuresimpl.whole_test.actinium.v9;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.constans.UIStrings.CLICK_TO_VIEW;

public class ELEM_169318_CI_Verify_NF_Toggle_button_Reporter_UI_Impl implements Feature {
    private String county;
    private List<String> countyNFValues;
    private String countyNFValue;
    private String email;
    private List<String> emailNFValues;
    private String emailNFValue;

    @Override
    public void init() {
        county = UIStrings.COUNTY;
        countyNFValues = List.of(NF.ASKU.getText(), NF.MASKED.getText(), NF.NASK.getText(), NF.NI.getText());
        countyNFValue = countyNFValues.get(0);
        email = UIStrings.EMAIL_ADDRESS;
        emailNFValues = List.of(NF.MASKED.getText(), NF.ASKU.getText(), NF.NASK.getText());
        emailNFValue = emailNFValues.get(0);
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .verifyAndSelectNFValues(county, countyNFValues, countyNFValue)
                .verifyAndSelectNFValues(email, emailNFValues, emailNFValue)
                .clickSave()
                .clickOnReporterInGrid(CLICK_TO_VIEW)
                .verifyEmailAddressNullFlavor(emailNFValue)
                .verifyCountyNullFlavor(countyNFValue);
    }
}
