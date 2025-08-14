package util;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import util.WebDriverFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    /**
     * Captura pantalla del driver actual y guarda en target/screenshots/
     * @param namePrefijo Nombre descriptivo para la captura (ej. nombre del step)
     * @return La ruta donde se guardó la captura
     */
    public static String takeScreenshot(String namePrefijo) {
        try {
            WebDriver driver = WebDriverFactory.getDriver();
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);

            String folder = "target/screenshots/";
            Files.createDirectories(Paths.get(folder));

            String path = folder + namePrefijo + "_" + System.currentTimeMillis() + ".png";
            Files.copy(srcFile.toPath(), Paths.get(path));

            FileLogger.logInfo("📸 Captura de pantalla guardada en: " + path);
            return path;

        } catch (IOException e) {
            FileLogger.logError("❌ Error al guardar captura de pantalla: " + e.getMessage());
            return null;
        }
    }
}
