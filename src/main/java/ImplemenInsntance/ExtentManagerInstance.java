package ImplemenInsntance;

import com.aventstack.extentreports.ExtentReports;
import util.Constant;

/**
 * Clase base para gestionar la instancia de ExtentReports
 */
public class ExtentManagerInstance extends Constant {

    /**
     * Instancia estática de ExtentReports para todos los tests.
     */
    protected static ExtentReports extent;

    /**
     * Evita instanciación externa
     */
    protected ExtentManagerInstance() {}
}
