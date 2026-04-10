package domain.web.featuresimpl.salesforce.login;

import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import utils.LocalizationUtils;
import utils.TestContext;

@Log
public class SwitchAppFeature implements Feature {
    private final SfAppName sfAppName;

    public SwitchAppFeature(SfAppName sfAppName) {
        this.sfAppName = sfAppName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        TestContext.setSfApp(sfAppName);
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .openApp(LocalizationUtils.translate(sfAppName.getValue()))
                .closeAllTabs();
    }

}