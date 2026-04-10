package utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Setter;

import java.util.List;

@Data
@Setter
@AllArgsConstructor
public class CsvObjectForTestData {

    private List<String> CSR_ID;
    private List<String> CASE_NUMBER;
    private List<String> CSR_NUMBER;
    private List<String> INTAKE_ID;
    private List<String> INTAKE_NUMBER;
    private List<String> STATUS;

    public CsvObjectForTestData() {
    }
}