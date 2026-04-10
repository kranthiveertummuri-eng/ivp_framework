package synapsert.models;

import data.SystemProperties;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static data.Constants.*;


public class CycleRepository {

    // private final static String testCycleName = "Cycle_" + LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
    private final static String testCycleName = SystemProperties.SUITENAME + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH.mm.ss"));
    private final static String date = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);

    public static NewCycle cycle ;

    public static NewCycle setCycle() {
        if (CYCLE.isBlank()) {
            cycle =
                    NewCycle.builder()
                            .name(testCycleName)
                            .environment(ENV)
                            .buildName(BUILD)
                            .plannedStartDate(date)
                            .plannedEndDate(date)
                            .build();
        } else {
            cycle =
                    NewCycle.builder()
                            .name(CYCLE)
                            .build();
        }
        return cycle;
    }

}
