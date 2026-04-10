package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.TestDataEnums.*;

public class TestData {
    public static final String delimiter = ",";
    public static Map<String, CsvObjectForTestData> csvMap = new HashMap<String, CsvObjectForTestData>();

    public static void readAndStoreTestData(String FILE_PATH) {
        try {
            File file = new File(FILE_PATH);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line = "";
            String[] tempArr;
            while ((line = br.readLine()) != null) {
                tempArr = line.split(delimiter);

                CsvObjectForTestData csvRowData = new CsvObjectForTestData();
                String jiraId = tempArr[JIRA_IDs.getColumIndex()];

                String csrId = tempArr[CSR_ID.getColumIndex()];
                List<String> csrIdList = new ArrayList();
                csrIdList.add(csrId);
                csvRowData.setCSR_ID(csrIdList);

                String caseNumber = tempArr[CASE_NUMBER.getColumIndex()];
                List<String> caseNumberList = new ArrayList();
                caseNumberList.add(caseNumber);
                csvRowData.setCASE_NUMBER(caseNumberList);

                String csrNumber = tempArr[CSR_NUMBER.getColumIndex()];
                List<String> csrNumberList = new ArrayList();
                csrNumberList.add(csrNumber);
                csvRowData.setCSR_NUMBER(csrNumberList);

                String intakeId = tempArr[INTAKE_ID.getColumIndex()];
                List<String> intakeIdList = new ArrayList();
                intakeIdList.add(intakeId);
                csvRowData.setINTAKE_ID(intakeIdList);

                String intakeNumber = tempArr[INTAKE_NUMBER.getColumIndex()];
                List<String> intakeNumberList = new ArrayList();
                intakeNumberList.add(intakeNumber);
                csvRowData.setINTAKE_NUMBER(intakeNumberList);

                String status = tempArr[STATUS.getColumIndex()];
                List<String> statusList = new ArrayList();
                statusList.add(status);
                csvRowData.setSTATUS(statusList);
                String[] caseIds = jiraId.split(" ");

                for (String id : caseIds) {

                    if (csvMap.containsKey(id)) {
                        System.out.println("id -->" + id);
                        CsvObjectForTestData rowData = csvMap.get(id);
                        CsvObjectForTestData clone = new CsvObjectForTestData();
                        CsvObjectForTestData cloneRowData = new CsvObjectForTestData();
                        rowData.getCSR_NUMBER().add(csvRowData.getCSR_NUMBER().get(0));
                        rowData.getCSR_ID().add(csvRowData.getCSR_ID().get(0));
                        rowData.getCASE_NUMBER().add(csvRowData.getCASE_NUMBER().get(0));
                        rowData.getINTAKE_ID().add(csvRowData.getINTAKE_ID().get(0));
                        rowData.getINTAKE_NUMBER().add(csvRowData.getINTAKE_NUMBER().get(0));
                        rowData.getSTATUS().add(csvRowData.getSTATUS().get(0));

                    } else {
                        id = id.trim();
                        csvMap.put(id, csvRowData);
                    }
                }
            }
            br.close();
            csvMap.get("ELEM-113174");
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}