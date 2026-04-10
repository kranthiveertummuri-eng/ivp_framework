package data.models.caseSubmission;

import data.enums.casesubmission.reportscheduler.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@EqualsAndHashCode
public class ReportParametersModel{
    private Integer id;
    private ProductName productName;
    private License license;
    private ReportForm reportForm;
    private Destination destination;
    private ReportSpelialistGroup reportSpelialistGroup;
    private Integer reportDueIn;
    private LocalDate reportDueOn;
}