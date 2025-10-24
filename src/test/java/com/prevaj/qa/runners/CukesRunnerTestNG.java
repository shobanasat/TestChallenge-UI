package com.prevaj.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
  features = "src/test/resources/features",
  glue = {"com.prevaj.qa.steps","com.prevaj.qa.hooks"},
  plugin = {"pretty","summary","html:target/cucumber-report.html"},
  monochrome = true
)
public class CukesRunnerTestNG extends AbstractTestNGCucumberTests { }
