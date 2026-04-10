package component;

import data.SystemProperties;

import java.io.*;
import java.util.Properties;
import java.util.Scanner;

public class sfdxExecute_SetInstanceUrl {

    public void executeSfdx() {
        FileInputStream fis;
        Properties prop = new Properties();
        try {
            String sfdxCommand = null;
            sfdxCommand = SystemProperties.SFDX_SET_INSTANCE_URL.replace("{InstanceUrl}", SystemProperties.getValue("API_BASE_URL"));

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

               /* BufferedReader reader =
                        new BufferedReader(new InputStreamReader(proc1.getInputStream()));*/

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(proc1.getInputStream()));

                int cntLn = 1;
                while ((reader.readLine()) != null) {
                    System.out.println("Output line no - " + cntLn + ":: " + reader.readLine());
                    cntLn++;
                }
                proc1.destroy();
            } else {
                Process process = Runtime.getRuntime().exec(sfdxCommand);
                try {
                    System.out.println("Exit Code-->" + process.waitFor());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(process.getInputStream()));
                int cntLn = 1;
                while ((reader.readLine()) != null) {
                    System.out.println("Output line no - " + cntLn + ":: " + reader.readLine());
                    cntLn++;
                }
                process.destroyForcibly();
                process.destroy();
            }

        } catch (IllegalMonitorStateException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
