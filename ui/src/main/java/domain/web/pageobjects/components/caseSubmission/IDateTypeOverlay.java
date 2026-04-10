package domain.web.pageobjects.components.caseSubmission;

import java.time.LocalDate;


public interface IDateTypeOverlay {

    IDateTypeOverlay setLocalReceiptDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setManufacturerReceiptDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setDueDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setSubmissionDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setMDNReceivedDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setTransmittedDate(LocalDate startDate, LocalDate endDate);

    IDateTypeOverlay setCentralDate(LocalDate startDate, LocalDate endDate);

    void save();
}
