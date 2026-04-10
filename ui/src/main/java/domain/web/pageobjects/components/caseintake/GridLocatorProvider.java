package domain.web.pageobjects.components.caseintake;

import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.IGridConfiguration;
import org.openqa.selenium.By;

public class GridLocatorProvider {

    public static IGridConfiguration getGrid() {
        return IntakeGridSingletonHelper.INSTANCE;
    }

    public static IGridConfiguration getSDGrid() {
        return IntakeSDGridSingletonHelper.INSTANCE;
    }

    public static IGridConfiguration getSMGrid() {
        return SubmissionWorklistGridSingletonHelper.INSTANCE;
    }

    public static IGridConfiguration getComponentGrid() {
        return IntakeComponentGridSingletonHelper.INSTANCE;
    }

    private static class IntakeGridSingletonHelper {
        private static final IGridConfiguration INSTANCE =
                new IGridConfiguration() {
                    @Override
                    public GridLocator getParentLocator() {
                        return new GridLocator(By.cssSelector("table.forceRecordLayout"));
                    }

                    @Override
                    public GridLocator getColumnLocator() {
                        return new GridLocator(By.cssSelector("thead th .slds-checkbox--faux, .slds-truncate"));
                    }

                    @Override
                    public GridLocator getRowsLocator() {
                        return new GridLocator(By.cssSelector("tbody tr"));
                    }

                    @Override
                    public GridLocator getCellsLocator() {
                        return new GridLocator(By.cssSelector("span.slds-grid:not(.checkbox-container)"));
                    }

                    @Override
                    public int getStartColIndex() {
                        return 0;
                    }
                };
    }

    private static class IntakeSDGridSingletonHelper {
        private static final IGridConfiguration INSTANCE =
                new IGridConfiguration() {
                    @Override
                    public GridLocator getParentLocator() {
                        return new GridLocator(By.cssSelector("table.slds-table"));
                    }

                    @Override
                    public GridLocator getColumnLocator() {
                        return new GridLocator(By.cssSelector("th[scope=col] div.slds-truncate"));
                    }

                    @Override
                    public GridLocator getRowsLocator() {
                        return new GridLocator(By.cssSelector("tbody tr"));
                    }

                    @Override
                    public GridLocator getCellsLocator() {
                        return new GridLocator(By.cssSelector("th[class*=DynamicTableRow]"));
                    }

                    @Override
                    public int getStartColIndex() {
                        return 0;
                    }
                };
    }

    private static class IntakeComponentGridSingletonHelper {
        private static final IGridConfiguration INSTANCE =
                new IGridConfiguration() {
                    @Override
                    public GridLocator getParentLocator() {
                        return new GridLocator(By.cssSelector("table.slds-table"));
                    }

                    @Override
                    public GridLocator getColumnLocator() {
                        return new GridLocator(By.cssSelector("th[scope=col] lightning-primitive-header-factory .slds-truncate"));
                    }

                    @Override
                    public GridLocator getRowsLocator() {
                        return new GridLocator(By.cssSelector("tbody tr"));
                    }

                    @Override
                    public GridLocator getCellsLocator() {
                        return new GridLocator(By.cssSelector("span.slds-grid"));
                    }

                    @Override
                    public int getStartColIndex() {
                        return 0;
                    }
                };
    }

    private static class SubmissionWorklistGridSingletonHelper {
        private static final IGridConfiguration INSTANCE =
                new IGridConfiguration() {
                    @Override
                    public GridLocator getParentLocator() {
                        return new GridLocator(By.cssSelector("table.slds-table"));
                    }

                    @Override
                    public GridLocator getColumnLocator() {
                        return new GridLocator(By.cssSelector("th[scope=col] .slds-truncate"));
                    }

                    @Override
                    public GridLocator getRowsLocator() {
                        return new GridLocator(By.cssSelector("tbody tr"));
                    }

                    @Override
                    public GridLocator getCellsLocator() {
                        return new GridLocator(By.cssSelector("span.slds-grid, .status-text") );
                    }

                    @Override
                    public int getStartColIndex() {
                        return 0;
                    }
                };
    }
}