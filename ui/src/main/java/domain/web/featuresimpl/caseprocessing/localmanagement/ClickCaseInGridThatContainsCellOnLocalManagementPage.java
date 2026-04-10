package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.WaitUtils;

import static utils.JavaScriptFunction.waitForHTML;

public class ClickCaseInGridThatContainsCellOnLocalManagementPage implements Feature {

    private final String gridName;
    private final String cellText;

    public ClickCaseInGridThatContainsCellOnLocalManagementPage(String gridName, String cellText) {
        this.gridName = gridName;
        this.cellText = cellText;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalManagementPage()
                .clickLocalPackageInGrid(gridName, cellText);
        waitForHTML();
    }
}
