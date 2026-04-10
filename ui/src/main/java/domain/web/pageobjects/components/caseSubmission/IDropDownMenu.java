package domain.web.pageobjects.components.caseSubmission;

public interface IDropDownMenu<T> {

    T delete();

    IDropDownMenu verifyEditButtonDisabled();

    IDropDownMenu verifyEditButtonEnabled();

    T addNew();

    T edit();

    Object editList();

    T exportXLSX();

    T exportPDF();

    T clickOnItemByName(String itemName);

    IDropDownMenu<T> verifyDeleteButtonDisabled();

    IDropDownMenu<T> verifyDeleteButtonEnabled();

    IDropDownMenu<T> searchWorklist(String woorklist);

    void verifyItemsContainsPattern(String item);

    void verifyItemNotPresent(String item);

    void verifyIsItemPresent(String item);

    Boolean isItemPresent(String item);
}
