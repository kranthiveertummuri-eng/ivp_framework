package domain.web.pageobjects.components.caseSubmission;

public interface IWorkListPagination<T> {

    IWorkListPagination<T> nextPage();

    IWorkListPagination<T> previousPage();

    IWorkListPagination<T> firstPage();

    IWorkListPagination<T> lastPage();

    IWorkListPagination<T> goToPage(Integer pageNumber);

    IWorkListPagination<T> verifyPageSelected(Integer pageNumber);

    IWorkListPagination<T> verifyLastPageSelected();

    IWorkListPagination<T> verifyLastPageButtonDisabled();

    IWorkListPagination<T> verifyNextPageButtonDisabled();

    IWorkListPagination<T> verifyFirstPageButtonDisabled();

    IWorkListPagination<T> verifyPreviousPageButtonDisabled();

    Integer getLastPageText();

    Integer getCountOfPages();

    boolean ifOnlyOnePageDisplayed();

    Boolean isPaginationSectionExists();
}
