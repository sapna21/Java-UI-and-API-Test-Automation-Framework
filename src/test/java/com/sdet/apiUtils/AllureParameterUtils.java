
package com.sdet.apiUtils;

import io.qameta.allure.Allure;
import io.qameta.allure.model.Parameter;

public final class AllureParameterUtils {

    // Prevent object creation
    private AllureParameterUtils() {
    }

    public static void showUserIdOnly(
            String testName,
            int userId,
            int expectedStatusCode,
            String expectedName,
            String expectedEmail) {

        // Update Allure test name and hide default parameters
        Allure.getLifecycle().updateTestCase(testResult -> {

            testResult.setName(testName + " - User ID: " + userId);

            testResult.getParameters().forEach(parameter ->
                    parameter.setMode(Parameter.Mode.HIDDEN));
        });

        // Attach complete test data
        String testData =
                "User ID: " + userId + "\n" +
                "Expected Status Code: " + expectedStatusCode + "\n" +
                "Expected Name: " + expectedName + "\n" +
                "Expected Email: " + expectedEmail;

        Allure.addAttachment(
                "Test Data",
                "text/plain",
                testData
        );
    }
}
