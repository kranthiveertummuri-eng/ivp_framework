package component;

import data.SystemProperties;

import java.io.*;
import java.util.Properties;
import java.util.Scanner;
import java.util.stream.Collectors;

public class sfdxExecute_GetCaseWorkflowStateCode {

    public String executeSfdx(String sessionId, String caseWorkflowState, String corePackage) {
        FileInputStream fis;
        Properties prop = new Properties();
        try {
            String sfdxCommand = null;
            sfdxCommand = SystemProperties.SFDX_GET_CASE_WORKFLOW_STATE_CODE.replace("{SessionId}", sessionId).replace("{WorkflowState}", caseWorkflowState)
                                                .replace("{CorePackage}", corePackage);

            System.err.println("Executing SFDX -->" + sfdxCommand);

            if (SystemProperties.DRIVER_TYPE.equals("REMOTE")) {
                sfdxCommand = sfdxCommand.replace("cmd /c ", "");
                String shFilePath = SystemProperties.USERDIR + SystemProperties.FILE_SEPERATOR + "executeSfdx.sh";
                File f = new File(shFilePath);
                if (f.exists()) {
                    f.delete();
                }
                f.createNewFile();
                FileWriter fw = new FileWriter(f, false);
                fw.write("#!/bin/bash\n");
                fw.write(sfdxCommand);
                fw.close();

                File file = new File(shFilePath);
                Scanner sc = new Scanner(file);

                // we just need to use \\Z as delimiter
                sc.useDelimiter("\\Z");
                System.out.println("Reading sh file::" + sc.next());

                String chmodCommand = "chmod +x " + shFilePath;
                Runtime.getRuntime().exec(new String[] {"bash", "-c", chmodCommand});

                Process proc1 = Runtime.getRuntime().exec(new String[] {"bash", "-c", shFilePath});

                try {
                    System.out.println("Exit Code-->" + proc1.waitFor());
                } catch (Exception e) {
                    e.printStackTrace();
                }

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(proc1.getInputStream()));
                int cntLn = 1;
                String lines = reader.lines().collect(Collectors.joining());
                while ((reader.readLine()) != null) {
                    System.out.println("Output line no - " + cntLn + ":: " + reader.readLine());
                    cntLn++;
                }
                if (lines.contains("Total number of records")) {
                    lines = lines.substring(lines.lastIndexOf("─") + 1, lines.indexOf("Total"));
                    proc1.destroy();
                    return lines;
                } else
                    return "Unable to get the record ID";

            } else {
                Process process = Runtime.getRuntime().exec(sfdxCommand);
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(process.getInputStream()));
                int cntLn = 1;
                String lines = reader.lines().collect(Collectors.joining());
                while ((reader.readLine()) != null) {
                    System.out.println("Output line no - " + cntLn + ":: " + reader.readLine());
                    cntLn++;
                }
                if (lines.contains("Total number of records")) {
                    System.err.println("COMPLETE RESPONSE -->>" + lines);
                    lines = lines.replaceAll("[^\\x00-\\x7F]","");
                    lines = lines.substring(17, lines.indexOf("Total")).trim();
                    process.destroyForcibly();
                    process.destroy();
                    return lines;
                } else
                    return "Unable to get the record ID";
            }

        } catch (IllegalMonitorStateException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
