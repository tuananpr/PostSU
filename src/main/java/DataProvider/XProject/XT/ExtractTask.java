package DataProvider.XProject.XT;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static DataProvider.ExcelDataProvider.convertToDataProvider;
import static DataProvider.ExcelDataProvider.getFilteredDataByColumns;

public class ExtractTask {


    @DataProvider(name = "XT_Create_UploadFiles_ExtractTask_Private")
    public static Object[][] getXT_Create_UploadFiles_ExtractTask_PrivateData() throws IOException {
        List<String> columns = Arrays.asList(
                "Function",
                "ImportDataType",
                "GroupDiseasesName",
                "DiseaseName",
                "ExtractTaskName",
                "ExtractTaskDescription",
                "Timeout"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","XT","XT_Create_UploadFiles_ExtractTask_Private", columns));
    }

    @DataProvider(name = "Scenario_XTTask_Upload_DefaultDisease_Private")
    public static Object[][] getScenario_XTTask_Upload_DefaultDisease_PrivateData() throws IOException {
        List<String> columns = Arrays.asList(
                "Function",
                "ImportDataType",
                "GroupDiseasesName",
                "DiseaseName",
                "ExtractTaskName",
                "ExtractTaskDescription",
                "Timeout"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","Scenario1","Scenario_XTTask_Upload_DefaultDisease_Private", columns));
    }

    @DataProvider(name = "Scenario_XTTask_ViewDetails")
    public static Object[][] getScenario_XTTask_ViewDetailsData() throws IOException {
        List<String> columns = Arrays.asList(
                "DiseaseName",
                "PatientName",
                "DocumentName"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","Scenario1","Scenario_XTTask_ViewDetails", columns));
    }

    @DataProvider(name = "xtTask_Clone_FHIRFile_DefaultDisease_Private")
    public static Object[][] getxtTask_Clone_FHIRFile_DefaultDisease_PrivateData() throws IOException {
        List<String> columns = Arrays.asList(
                "Function",
                "ImportDataType",
                "GroupDiseasesName",
                "DiseaseName",
                "ExtractTaskName",
                "ExtractTaskDescription",
                "Timeout"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","XT","XT_Create_FHIRFile_ExtractTask_Private", columns));
    }

    @DataProvider(name = "xtTask_Clone_FHIRNextGen_DefaultDisease_Private")
    public static Object[][] getxtTask_Clone_FHIRNextGen_DefaultDisease_PrivateData() throws IOException {
        List<String> columns = Arrays.asList(
                "Function",
                "ImportDataType",
                "GroupDiseasesName",
                "DiseaseName",
                "ExtractTaskName",
                "ExtractTaskDescription",
                "Timeout"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","XT","XT_Create_FHIRNextGen_ExtractTask_Private", columns));
    }

    @DataProvider(name = "xtTask_Clone_CloudMinIO_DefaultDisease_Private")
    public static Object[][] getxtTask_Clone_CloudMinIO_DefaultDisease_PrivateData() throws IOException {
        List<String> columns = Arrays.asList(
                "Function",
                "ImportDataType",
                "DataName",
                "GroupDiseasesName",
                "DiseaseName",
                "ExtractTaskName",
                "ExtractTaskDescription",
                "Timeout"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","XT","XT_Create_CloudMinIO_ExtractTask_Private", columns));
    }

}
