package DataProvider.XProject;


import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import static DataProvider.ExcelDataProvider.convertToDataProvider;
import static DataProvider.ExcelDataProvider.getFilteredDataByColumns;

public class AccountManagerProvider {

    @DataProvider(name = "SignIn_ITAdmin")
    public static Object[][] getSignIn_ITAdminData() throws IOException {
        List<String> columns = Arrays.asList(
                "Email",
                "Password"
                );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","SignIn","SignIn_ITAdmin_Tyler", columns));
    }

    @DataProvider(name = "Scenario_SignIn_ITAdmin_Org2")
    public static Object[][] getScenario_SignIn_ITAdmin_Org2Data() throws IOException {
        List<String> columns = Arrays.asList(
                "Email",
                "Password"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","Scenario1","SignIn_ITAdmin_Org2", columns));
    }

    @DataProvider(name = "SignIn_NewPassword_ITAdmin")
    public static Object[][] getSignIn_NewPassword_ITAdminData() throws IOException {
        List<String> columns = Arrays.asList(
                "Email",
                "NewPassword"
        );

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","SignIn","SignIn_ITAdmin_Tyler", columns));
    }

    @DataProvider(name = "Profile_LizAI_Admin")
    public static Object[][] getProfile_LizAI_AdminData() throws IOException {
        List<String> columns = Arrays.asList(
                "DisplayName",
                "Title",
                "FirstName",
                "LastName",
                "DOB",
                "Gender",
                "Phone",
                "Country",
                "Region",
                "City",
                "Address");

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","Profile", "Profile_LizAI_Admin", columns));
    }

    @DataProvider(name = "Profile_IT_Admin")
    public static Object[][] getProfile_IT_AdminData() throws IOException {
        List<String> columns = Arrays.asList(
                "DisplayName",
                "Title",
                "FirstName",
                "LastName",
                "DOB",
                "Gender",
                "Phone",
                "Country",
                "Region",
                "City",
                "Address");

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","Profile", "Profile_IT_Admin", columns));
    }

    @DataProvider(name = "ChangePassword_ITAdmin")
    public static Object[][] getChangePassword_ITAdminData() throws IOException {
        List<String> columns = Arrays.asList(
                "NewPassword",
                "OldPassword");

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","ChangePassword", "ChangePassword_ITAdmin", columns));
    }

    @DataProvider(name = "SignUpNewAccount")
    public static Object[][] getSignUpNewAccountData() throws IOException {
        List<String> columns = Arrays.asList(
                "DeviceID",
                "Email",
                "Password",
                "Name",
                "FirstName",
                "LastName",
                "Phone",
                "Language",
                "UserPlatform");

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","SignUp", "SignUp_NewAccount", columns));
    }

    @DataProvider(name = "Recovery_UserAccount")
    public static Object[][] getRecovery_UserAccountData() throws IOException {
        List<String> columns = Arrays.asList(
                "DeviceID",
                "Language",
                "UserPlatform");

        return convertToDataProvider(getFilteredDataByColumns("UI_ITAdmin_Data.xlsx","RecoveryPassword", "Recovery_UserAccount", columns));
    }


}
