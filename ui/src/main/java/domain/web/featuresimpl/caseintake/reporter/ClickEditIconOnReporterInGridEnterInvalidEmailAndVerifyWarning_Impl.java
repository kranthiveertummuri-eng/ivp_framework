package domain.web.featuresimpl.caseintake.reporter;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

public class ClickEditIconOnReporterInGridEnterInvalidEmailAndVerifyWarning_Impl implements Feature {

    private String reporterName;
    private String warningMessage;
    private String emailWithIncorrectDomain;

    public ClickEditIconOnReporterInGridEnterInvalidEmailAndVerifyWarning_Impl(String reporterName) {
        this.reporterName = reporterName;
    }

    @Override
    public void init() {
        emailWithIncorrectDomain = "dgshya-----@dna.com";
        warningMessage = LocalizationUtils.translate(UIStrings.EMAIL_ID_IS_NOT_FORMED_CORRECTLY);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickReporterEditIcon(reporterName)
                .enterEmailAddress(emailWithIncorrectDomain)
                .enterEmailAddress(emailWithIncorrectDomain)
                .verifyEmailAddressWarningMessage(warningMessage);

    }
}

