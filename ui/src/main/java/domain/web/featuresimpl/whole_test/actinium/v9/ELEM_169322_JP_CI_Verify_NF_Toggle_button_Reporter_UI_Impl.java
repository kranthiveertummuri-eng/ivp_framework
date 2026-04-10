package domain.web.featuresimpl.whole_test.actinium.v9;

import data.constans.UIStrings;
import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

import java.util.List;

import static data.constans.UIStrings.CLICK_TO_VIEW;

public class ELEM_169322_JP_CI_Verify_NF_Toggle_button_Reporter_UI_Impl implements Feature {
    private String county;
    private List<String> countyNFValues;
    private String countyNFValue;
    private String email;
    private List<String> emailNFValues;
    private String emailNFValue;

    @Override
    public void init() {

        county = LocalizationUtils.translate(UIStrings.COUNTY);
        countyNFValues = List.of(LocalizationUtils.translate(NF.ASKU.getText()),
                LocalizationUtils.translate(NF.MASKED.getText()),
                LocalizationUtils.translate(NF.NASK.getText()),
                LocalizationUtils.translate(NF.NI.getText()));
        countyNFValue = countyNFValues.get(0);
        email = LocalizationUtils.translate(UIStrings.EMAIL_ADDRESS);
        emailNFValues = List.of(LocalizationUtils.translate(NF.MASKED.getText()),
                LocalizationUtils.translate(NF.ASKU.getText()),
                LocalizationUtils.translate(NF.NASK.getText()));
        emailNFValue = emailNFValues.get(0);

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .verifyAndSelectNFValues(county, countyNFValues, countyNFValue)
                .verifyAndSelectNFValues(email, emailNFValues, emailNFValue)
                .clickSave()
                .clickOnReporterInGrid(LocalizationUtils.translate(CLICK_TO_VIEW))
                .verifyEmailAddressNullFlavor(emailNFValue)
                .verifyCountyNullFlavor(countyNFValue);
    }
}
