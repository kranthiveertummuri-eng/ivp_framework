package domain.web.pageobjects.components.caseprocessing;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.LightingCombobox;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;
import helpers.EnvironmentHelper;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.JavaScriptFunction.waitForPageLoad;

public class CsrNavigationPanel implements ICsrNavigationPanel {

    private SelenideElement csrNavigationParent, parent, selectGlobalFormOptionHeader, proceedGlobalFormButton;
    private LightingCombobox<CsrNavigationPanel> csrNavigationComboBox;

    public CsrNavigationPanel() {
        waitForHTML();
        this.csrNavigationParent = $("." + EnvironmentHelper.ENV.getCoreNameSpace() + "CSR_Navigation");
        this.selectGlobalFormOptionHeader = $x(".//h2[text()='Select one of the below options to Proceed:']");
        this.proceedGlobalFormButton = $x(".//section[contains(@class,'_NavigateToGlobal')]//button[@title='Proceed']");
        csrNavigationComboBox = new LightingCombobox<>(csrNavigationParent, "", this);
    }

    @Override
    public IReportListPage openRegulatoryReports(){
        csrNavigationComboBox.selectItem("Regulatory Reports");
        WaitUtils.waitForSpinnerToDisappear();;
        return SubmissionsPageFactory.getReportListPage();
    }
}