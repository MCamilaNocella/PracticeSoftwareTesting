package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
    private WebDriver driver;

    //Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By firstNameInput = By.id("first_name");
    private By lastNameInput = By.id("last_name");
    private By dateOfBirthInput = By.id("dob");
    private By streetInput = By.id("street");
    private By postalCodeInput = By.id("postal_code");
    private By cityInput = By.id("city");
    private By stateInput = By.id("state");
    private By countrySelect = By.id("country");
    private By phoneInput = By.id("phone");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By submitButton = By.cssSelector("button[type='submit']");

    //Actions
    public void enterFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        driver.findElement(dateOfBirthInput).sendKeys(dateOfBirth);
    }

    public void enterStreet(String street) {
        driver.findElement(streetInput).sendKeys(street);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeInput).sendKeys(postalCode);
    }

    public void enterCity(String city) {
        driver.findElement(cityInput).sendKeys(city);
    }

    public void enterState(String state) {
        driver.findElement(stateInput).sendKeys(state);
    }

    public void selectCountry(String country) {
        Select select = new Select(driver.findElement(countrySelect));
        select.selectByVisibleText(country);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickRegister() {
        driver.findElement(submitButton).click();
    }

    //full method
    public void registerUser(
            String firstname, String lastName, String dateOfBirth, String street, String postalCode,
            String city, String state, String country, String phone, String email, String password) {

            enterFirstName(firstname);
            enterLastName(lastName);
            enterDateOfBirth(dateOfBirth);
            enterStreet(street);
            enterPostalCode(postalCode);
            enterCity(city);
            enterState(state);
            selectCountry(country);
            enterPhone(phone);
            enterEmail(email);
            enterPassword(password);
            clickRegister();
    }
}
