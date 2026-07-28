package com.hybrid.automationpackage.base;

import io.restassured.RestAssured;
import listeners.ExtentListener;
import utils.ConfigReader;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

@Listeners(ExtentListener.class)
public class BaseTestAPI {

    @BeforeTest
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getProperty("api.base.url");
    }
}
