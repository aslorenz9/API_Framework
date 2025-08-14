package steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import extentManager.ExtentManager;
import io.cucumber.java.*;
import util.FileLogger;
import util.ParameterHandler;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class Hooks {


    public static ExtentReports extent;
    public static ExtentTest scenarioTest;

    @BeforeAll
    public static void setupAll() {
        extent = ExtentManager.getExtent();
        FileLogger.logInfo("🛠️ ExtentReports inicializado en Hooks");
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        ParameterHandler.clear();
        if (extent != null) {
            scenarioTest = extent.createTest(scenario.getName());
            FileLogger.logInfo("🚀 Iniciando escenario: " + scenario.getName());
        } else {
            FileLogger.logWarning("⚠️ ExtentReports no inicializado, los pasos no se registrarán en HTML");
        }
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            Hooks.scenarioTest.fail("❌ Step fallido");
            FileLogger.logError("❌ Step fallido en escenario: " + scenario.getName());
        } else {
            Hooks.scenarioTest.pass("✅ Step pasado");
            FileLogger.logInfo("✅ Step pasado en escenario: " + scenario.getName());
        }
    }

    @After
    public void afterScenario() {
        ParameterHandler.clear();
        FileLogger.logInfo("🏁 Escenario finalizado");
    }

    @AfterAll
    public static void tearDownAll() {
        ExtentManager.flushReports(); // 🔹 flush seguro

        // Abrir el reporte automáticamente usando ruta absoluta
        try {
            File htmlFile = new File(ExtentManager.reportFilePath);
            if (htmlFile.exists()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
                FileLogger.logInfo("🌐 Reporte abierto automáticamente: " + htmlFile.getAbsolutePath());
            } else {
                FileLogger.logError("❌ El archivo del reporte no fue encontrado: " + htmlFile.getAbsolutePath());
            }
        } catch (IOException e) {
            FileLogger.logError("❌ Error al intentar abrir el reporte: " + e.getMessage());
        }
    }
}
