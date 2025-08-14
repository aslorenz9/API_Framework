package util;

import config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;
import java.time.Duration;

public class WebDriverFactory {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverThread.get() == null) {
            String browser = ConfigManager.getProperty("browser").toLowerCase();
            boolean autoUpdate = Boolean.parseBoolean(ConfigManager.getProperty("webdriver_auto_update"));
            WebDriver driver = switch (browser) {
                case "chrome" -> {
                    String chromePath = ConfigManager.getProperty("chrome_driver_path");
                    yield initDriver(chromePath, autoUpdate, "chrome");
                }
                case "firefox" -> {
                    String firefoxPath = ConfigManager.getProperty("firefox_driver_path");
                    yield initDriver(firefoxPath, autoUpdate, "firefox");
                }
                case "edge" -> {
                    String edgePath = ConfigManager.getProperty("edge_driver_path");
                    yield initDriver(edgePath, autoUpdate, "edge");
                }
                default -> throw new RuntimeException("Navegador no soportado: " + browser);
            };

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driverThread.set(driver);
        }
        return driverThread.get();
    }

    private static WebDriver initDriver(String localPath, boolean autoUpdate, String browser) {
        WebDriver driver;
        File driverFile = new File(localPath);

        try {
            if (driverFile.exists()) {
                // Usar driver local
                System.setProperty("webdriver." + browser + ".driver", localPath);
            } else if (autoUpdate) {
                // Actualizar driver desde WebDriverManager
                switch (browser) {
                    case "chrome":
                        WebDriverManager.chromedriver().setup();
                        break;
                    case "firefox":
                        WebDriverManager.firefoxdriver().setup();
                        break;
                    case "edge":
                        WebDriverManager.edgedriver().setup();
                        break;
                }
            } else {
                throw new RuntimeException("❌ No se encontró el driver local: " + localPath);
            }

            switch (browser) {
                case "chrome":
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");
                    driver = new ChromeDriver(options);
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                default:
                    throw new RuntimeException("Navegador no soportado: " + browser);
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al inicializar el driver " + browser + ": " + e.getMessage(), e);
        }

        return driver;
    }

    public static void quitDriver() {
        if (driverThread.get() != null) {
            driverThread.get().quit();
            driverThread.remove();
        }
    }
}
