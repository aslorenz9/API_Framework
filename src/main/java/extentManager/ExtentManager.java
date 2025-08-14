package extentManager;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import util.Constant;
import util.FileLogger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;
    public static String reportFilePath; // Ruta absoluta del reporte

    public static ExtentReports getExtent() {
        if (extent == null) {
            try {
                // Crear carpeta de reportes si no existe
                Files.createDirectories(Paths.get(Constant.PATH_REPORT));
                FileLogger.logInfo("📂 Carpeta de reportes creada: " + Constant.PATH_REPORT);

                // Timestamp dinámico
                String timeStamp = new SimpleDateFormat("yyyy_MM_dd__HH_mm_ss").format(new Date());

                // Ruta absoluta del archivo HTML
                reportFilePath = Paths.get(Constant.PATH_REPORT, Constant.NAME_REPORT + timeStamp + Constant.EXT_REPORT)
                        .toAbsolutePath()
                        .toString();

                // Copiar logo solo si existe
                if (Files.exists(Paths.get("src/main/resources/extent-report/logo.png"))) {
                    Files.copy(
                            Paths.get("src/main/resources/extent-report/logo.png"),
                            Paths.get(Constant.PATH_REPORT, "logo.png"),
                            StandardCopyOption.REPLACE_EXISTING
                    );
                    FileLogger.logInfo("📌 Logo copiado al folder de reportes");
                } else {
                    FileLogger.logWarning("⚠️ Logo no encontrado, se omitirá");
                }

                // Inicializar ExtentSparkReporter
                ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFilePath);

                // Configuración segura: si no existe config XML, no falla
                if (Files.exists(Paths.get("src/main/resources/extent-config.xml"))) {
                    sparkReporter.loadXMLConfig("src/main/resources/extent-config.xml");
                } else {
                    FileLogger.logWarning("⚠️ extent-config.xml no encontrado, usando configuración por defecto");
                }

                sparkReporter.config().setTheme(Theme.DARK);
                sparkReporter.config().setReportName("<img src='logo.png' height='40'/> Automation Report");

                // Crear instancia ExtentReports
                extent = new ExtentReports();
                extent.attachReporter(sparkReporter);
                FileLogger.logInfo("✅ ExtentReports listo para uso");

            } catch (IOException e) {
                FileLogger.logError("❌ No se pudo inicializar ExtentReports: " + e.getMessage());
            }
        }
        return extent;
    }

    // Flush seguro al final de la suite
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
            FileLogger.logInfo("📢 ExtentReports generado y flushed");
            if (!Files.exists(Paths.get(reportFilePath))) {
                FileLogger.logWarning("❌ El archivo del reporte no fue encontrado: " + reportFilePath);
            }
        } else {
            FileLogger.logWarning("⚠️ ExtentReports no inicializado, nada que flush");
        }
    }
}
