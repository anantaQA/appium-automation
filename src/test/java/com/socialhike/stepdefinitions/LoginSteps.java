package com.socialhike.stepdefinitions;

import com.socialhike.pages.HomePage;
import com.socialhike.pages.LoginPage;
import com.socialhike.pages.OnboardingPage;
import com.socialhike.pages.WelcomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Login step definitions driving the real Social Hike auth flow:
 *   Onboarding (Skip) -> Welcome (I already have an account) -> Login form.
 */
public class LoginSteps {

    private LoginPage loginPage;
    private HomePage homePage;

    @Given("the user is on the Social Hike login screen")
    public void the_user_is_on_the_login_screen() {
        new OnboardingPage().skipIfPresent();
        WelcomePage welcome = new WelcomePage();
        Assert.assertTrue(welcome.isDisplayed(), "Welcome screen was not displayed");
        loginPage = welcome.goToSignIn();
        Assert.assertTrue(loginPage.isDisplayed(), "Login screen was not displayed");
    }

    @When("the user signs in with email {string} and password {string}")
    public void the_user_signs_in(String email, String password) {
        loginPage.login(email, password);
    }

    @Then("the user should land on the home screen")
    public void the_user_should_land_on_home() {
        homePage = new HomePage();
        Assert.assertTrue(homePage.isLoggedIn(),
                "Expected the home screen (bottom nav) after a successful login");
    }

    @Then("the user should stay on the login screen")
    public void the_user_should_stay_on_login() {
        // Invalid credentials must NOT reach the home dashboard.
        Assert.assertTrue(loginPage.isDisplayed(),
                "Expected to remain on the login screen after an invalid login");
    }
}
