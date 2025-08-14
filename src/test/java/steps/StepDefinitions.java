package steps;

import config.ConfigManager;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import util.WebDriverFactory;
import util.FileLogger;

public class StepDefinitions {

    /**
     * Step que inicia la aplicación web según el nombre definido en config.properties
     * Ejemplo en feature: When I start [Google] application
     */
    @When("^I start \\[(.+)] application$")
    public void startApplication(String appName) {
        try {
            // 🔹 Obtiene la URL dinámica según el entorno configurado en 'env'
            String url = ConfigManager.getApplicationUrl(appName);

            // 🔹 Obtiene la instancia de WebDriver
            WebDriver driver = WebDriverFactory.getDriver();

            // 🔹 Navega a la URL
            driver.get(url);

            FileLogger.logInfo("🌐 Navegando a la aplicación " + appName + ": " + url);

        } catch (Exception e) {
            // 🔹 Registra el error usando FileLogger y propaga excepción para Cucumber
            FileLogger.logError("❌ Error al iniciar la aplicación " + appName + ": " + e.getMessage());
            throw new RuntimeException("❌ Error al iniciar la aplicación " + appName + ": " + e.getMessage(), e);
        }
    }
}
