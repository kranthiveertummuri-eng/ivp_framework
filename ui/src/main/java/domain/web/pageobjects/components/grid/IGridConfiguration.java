package domain.web.pageobjects.components.grid;

public interface IGridConfiguration {
    GridLocator getParentLocator();

    GridLocator getColumnLocator();

    GridLocator getRowsLocator();

    GridLocator getCellsLocator();

    int getStartColIndex();
}
