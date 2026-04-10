package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class VerifyHeaderFieldsOnCaseCompareFeature implements Feature {

    public VerifyHeaderFieldsOnCaseCompareFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyHeaderFieldPresent(LocalizationUtils.translate("Case Number"))
                .verifyHeaderFieldPresent(LocalizationUtils.translate("Last Modified Date"))
                .verifyHeaderFieldPresent(LocalizationUtils.translate("Case State"))
                .verifyHeaderFieldPresent(LocalizationUtils.translate("Intake Number"))
                .verifyHeaderFieldPresent(LocalizationUtils.translate("Intake Status"));
    }
}