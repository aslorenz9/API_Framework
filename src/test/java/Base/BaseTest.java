package Base;

import extentManager.ExtentManager;
import io.restassured.RestAssured;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import util.Constant;
import videoRecorder.VideoRecorder;

public class BaseTest extends BaseTestInstance{

    /**
     * Sets up the test environment before executing the test cases.
     * This method performs the following actions:
     * - Starts recording the test execution.
     * - Initializes the extent reporting mechanism.
     * - Configures the base URI for API requests.
     *
     * @throws Exception if an error occurs during setup.
     */
    @BeforeTest
    public void setUp() throws Exception
    {
       this.startRecording();
              this.getExtent();
                 this.baseURI();
    }

    /**
     * This method is executed after the test execution is completed.
     * It performs cleanup operations such as stopping the recording
     * and flushing any remaining data.
     *
     * @throws Exception if an error occurs during the cleanup process.
     */
    @AfterTest
    public void setDown() throws Exception
    {
       this.stopRecording();
            this.flush();
    }


    /**
     * Starts the video recording process.
     *
     * @throws Exception if an error occurs while starting the recording.
     */
    private void StartRecording() throws Exception {
        VideoRecorder.startRecording();
    } private void startRecording() throws Exception {
        this.StartRecording();
    }

    /**
     * Stops the video recording process.
     *
     * @throws Exception if an error occurs while stopping the recording.
     */
    private void StopRecording() throws Exception {
        VideoRecorder.stopRecording();
    } private void stopRecording() throws Exception {
        this.StopRecording();
    }

    /**
     * Creates a test instance using the ExtentReports framework.
     * The test is initialized with the name "GET Test 1".
     */
    public void CreateTest(){

        test = extent.createTest("GET Test 1");
    }
    public void createTest(String nameTest){

        this.CreateTest();
    }

    /**
     * Retrieves the extent instance using the ExtentManager.
     * This method initializes the `extent` variable by calling the
     * `getExtent` method from the ExtentManager class.
     */
    private void GetExtent(){
            extent = ExtentManager.getExtent();
    } private void getExtent(){
        this.GetExtent();
    }

    /**
     * Sets the base URI for REST Assured requests.
     * The base URI is retrieved from the constant `Constant.EXT_REPORT`.
     * This method configures the default base URI for all subsequent API requests
     * made using REST Assured.
     */
    private void BaseURI(){
        RestAssured.baseURI = (Constant.API_PAGO_CIFRADO);
    }  private void baseURI(){
        this.BaseURI();
    }

    /**
     * Flushes the current state of the extent reports.
     * This method ensures that all the data written to the report is saved
     * and the report is finalized for viewing or further processing.
     */
    private void Flush(){
            extent.flush();
    }  private void flush(){
        this.Flush();
    }


}
