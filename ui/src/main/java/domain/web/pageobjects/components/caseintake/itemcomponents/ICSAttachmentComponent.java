package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;

public interface ICSAttachmentComponent {
    ICSAttachmentComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSAttachmentComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    ICSAttachmentComponent isRowDisplayed(Row row, boolean isDisplayed);

    ICSAttachmentComponent verifyTableIsNotDisplayed();

    ICSAttachmentComponent scrollTo();
}
