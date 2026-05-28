package com.automation;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features") // Busca tus archivos .feature en src/test/resources/features
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "com.automation.steps") // Tus pasos
@ConfigurationParameter(key = Constants.PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html")
public class RunTest {
    // Se deja vacía intencionalmente
}

