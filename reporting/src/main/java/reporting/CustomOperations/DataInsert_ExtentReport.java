package reporting.CustomOperations;

import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import reporting.ExtentReports.ExtentTestManager;

public class DataInsert_ExtentReport {



    public static void jsonDataInsert(String StepName, String data){

        Markup m = MarkupHelper.createCodeBlock(data);
        ExtentTestManager.getTest().createNode(StepName).info(m);
    }



    public static void xmlDataInsert(String StepName, String data){

        Markup m = MarkupHelper.createCodeBlock(data, CodeLanguage.XML);
        ExtentTestManager.getTest().createNode(StepName).info(m);
    }


    public static void dataInsertion(String StepName, String data){

        ExtentTestManager.getTest().createNode(StepName).info(data);
    }

}
