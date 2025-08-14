package Base;

import ModelCollection.POST.ModelRoles;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

public class BaseTestInstance {

    /**
     * Logger instance for logging messages within the BaseTestInstance class.
     */

    /**
     * Instance of the ModelRoles class used for handling requests in the TestAPICodigoPostal class.
     */

    /**
     * Instance of ExtentTest used for reporting and logging test execution details.
     */

    /**
     * Instance of ExtentReports used for generating test execution reports.
     */
    protected static Logger log = LogManager.getLogger(BaseTestInstance.class.getName());
    public ModelRoles Request = new ModelRoles();
    protected ExtentTest test;
    protected ExtentReports extent;

}
