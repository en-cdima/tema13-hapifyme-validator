package com.qaschool.validators;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PostValidatorTest {

    private PostValidator postValidator;

    @BeforeClass
    public void setUp() {
        postValidator = new PostValidator();
    }

    @DataProvider(name = "postDataProvider")
    public Object[][] postDataProvider() {
        return new Object[][]{
                {"Acesta este un post valid", "POST_VALID"},
                {null, "ERROR_EMPTY"},
                {"", "ERROR_EMPTY"},
                {"Acest post vorbeste despre politică", "ERROR_FORBIDDEN"},
                {generateLongPost(), "ERROR_TOO_LONG"}
        };
    }

    @Test(dataProvider = "postDataProvider")
    public void testGetPostStatus(String postBody, String expectedStatus) {
        String actualStatus = postValidator.getPostStatus(postBody);
        assert actualStatus.equals(expectedStatus) : "Expected: " + expectedStatus + ", but got: " + actualStatus;
    }

    private String generateLongPost () {
        return "Acesta este un text foarte lung folosit pentru a testa validarea lungimii unei postări noi în aplicația hapifyme. "
                + "Scopul lui este să depășească limita de 250 de caractere astfel încât metoda getPostStatus să returneze "
                + "rezultatul corect de tip ERROR_TOO_LONG pentru acest scenariu de test.";
    }
}
