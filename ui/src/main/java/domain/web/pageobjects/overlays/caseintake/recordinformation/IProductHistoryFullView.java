package domain.web.pageobjects.overlays.caseintake.recordinformation;

public interface IProductHistoryFullView {
    IProductHistoryFullView verifyIndicationAsReported(final String value);

    IProductHistoryFullView verifyReactionAsReported(final String value);

    IProductHistoryFullView verifyProductNameAsReported(final String value);

    IProductHistoryFullView verifyStartDate(final String value);

    IProductHistoryFullView verifyEndDate(final String value);

    void closeRecordTab();
}
