package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions", "hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
    },
    monochrome = true,
    dryRun = false
)
public class TestRunner {
}


What each annotation and option means
Option

Purpose

@RunWith(Cucumber.class)

Runs Cucumber using JUnit 4

features

Location of .feature files

glue

Packages containing step definitions and hooks

plugin = "pretty"

Displays readable execution output

html:

Generates an HTML report

json:

Generates a JSON report

monochrome = true

Makes console output easier to read

dryRun = false

Executes steps rather than only checking step-definition mappings

Important: The glue values are Java package names, not folder paths. If your step definitions are in stepdefinitions and your hooks are in hooks, the configuration above is correct.


-------------------------------------------
TestRunner.java 


package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions{
	feature = "src/test/resources/features",
	glue = {stepdefinitions, hooks},
	plugin =
	{
		"pretty",
		"html:/target/cucumber-reports/cucumber.html",
		"json:/target/cucumber-reports/cucumber.html"
	},
	dryrun = false
	monochrome = true
	
}



pom.xml dependencies

<dependencies>
	<dependency>
		<groupId>org.seleniumhq.selenium</groupId>
		<artifactId>selenium-java</artifactId>
		<version>4.x.y</version>
	</dependency>

	<dependency>
		<groupId>io.cucumber</groupId>
		<artifactId>cucumber-java</artifactId>
		<version>7.3.0</version>
	</dependency>

	<dependency>
		<groupId>io.cucumber</groupId>
		<artifactId>cucumber-junit</artifactId>
		<version>7.3.0</version>
	</dependency>

	<dependency>
		<groupId>junit</groupId>
		<artifactId>junit</artifactId>
		<version>4.x.y</version>
	</dependency>

</dependencies>



	
