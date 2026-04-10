package domain.web.pageobjects.components.caseSubmission;

public interface IPagination<T> {

    IPagination<T> nextPage();

    IPagination<T> previousPage();

    IPagination<T> firstPage();

    IPagination<T> lastPage();

    IPagination<T> goToPage(Integer pageNumber);

    IPagination<T> verifyPageSelected(Integer pageNumber);

    IPagination<T> verifyLastPageSelected();

    IPagination<T> verifyLastPageButtonDisabled();

    IPagination<T> verifyNextPageButtonDisabled();

    IPagination<T> verifyFirstPageButtonDisabled();

    IPagination<T> verifyPreviousPageButtonDisabled();

    Integer getLastPageText();

    Integer getCountOfPages();

    Boolean isPaginationSectionExists();
}
