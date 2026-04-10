package domain.web.pageobjects.components.caseintake;

public interface IPotentialDuplicatesComponent<T> {
    void compare();

    IPotentialDuplicatesComponent<T> isPotentialDuplicatesComponentDisplayed(boolean isDisplayed);

    IPotentialDuplicatesComponent<T> verifyDuplicatesNotFoundMessageDisplayed();
}
