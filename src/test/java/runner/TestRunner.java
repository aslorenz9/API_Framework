package runner;

import config.ConfigManager;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "target/temp-features", // Directorio temporal donde se copiará la feature
        glue = {"steps"},
        plugin = {"pretty"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    static {
        try {
            // Leer ruta de feature desde runConfig.properties
            String featurePath = ConfigManager.getProperty("test_script_path");

            // Crear directorio temporal
            java.nio.file.Path tempDir = java.nio.file.Paths.get("target/temp-features");
            java.nio.file.Files.createDirectories(tempDir);

            // Copiar la feature al directorio temporal
            java.nio.file.Path source = java.nio.file.Paths.get(featurePath);
            java.nio.file.Path target = tempDir.resolve(source.getFileName());
            java.nio.file.Files.copy(source, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            System.out.println("✅ Feature copiada a: " + target.toAbsolutePath());
        } catch (Exception e) {
            throw new RuntimeException("❌ Error preparando feature dinámica: " + e.getMessage(), e);
        }
    }
}
