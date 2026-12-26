package com.hostelhub.automation.listeners;

import com.hostelhub.automation.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Optional retry analyzer controlled via config.properties (retry.max.count=0 by default).
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetry = ConfigReader.getMaxRetryCount();
        if (retryCount < maxRetry) {
            retryCount++;
            return true;
        }
        return false;
    }
}

