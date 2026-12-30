package com.veeva.automation.pages;

import com.veeva.automation.basepage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignUPPage extends BasePage {

    public SignUPPage(WebDriver driver) {
        super(driver);
    }

    private final By signUpName = By.xpath("//input[@type='text' or @data-qa='signup-name']");
    private final By signUpEmail = By.xpath("//input[@type='email' or @data-qa='signup-email']");
    private final By signUpButton = By.xpath("//button[@type='submit' and @data-qa='signup-button']");

    public void enterName(String name) {
        sendText(signUpName, name);
    }
    public void enterEmail(String email) {
        sendText(signUpEmail, email);
    }
    public void clickButton() {
        click(signUpButton);
    }
    public void createAccount(String Name, String Email) {
        enterName(Name);
        enterEmail(Email);
        clickButton();
        //https://automationexercise.com/signup
    }

    private final By genderMale = By.xpath("//div[@class='radio-inline']/label[@for='id_gender1']");
    private final By genderFemale = By.xpath("//div[@class='radio-inline']/label[@for='id_gender2']");
    public void enter_gender(String title) {
        if (title.equals("Mr."))
            click(genderMale);
        else if (title.equals("Mrs."))
            click(genderFemale);
    }

    private final By passWord = By.xpath("//input[@type='password' and @id='password']");
    public void enter_password(String pass) {
        sendText(passWord, pass);
    }

    private final By dateOfBirthDropDown = By.xpath("//select[@data-qa='days' and @id='days']");
    private final By MonthDropDown = By.xpath("//select[@data-qa='months' and @id='months']");
    private final By YearDropDown = By.xpath("//select[@data-qa='years' and @id='years']");
    public void select_by_dropdown(String DOB, String Month, String year) {
        Select selectDay = new Select(waitForTheVisibility(dateOfBirthDropDown));
        selectDay.selectByVisibleText(DOB);

        Select selectMonth = new Select(waitForTheVisibility(MonthDropDown));
        selectMonth.selectByVisibleText(Month);

        Select selectYear = new Select(waitForTheVisibility(YearDropDown));
        selectYear.selectByVisibleText(year);
    }

    By checkBoxForNewsLatter = By.xpath("//input[@type='checkbox' and @id='newsletter']");
    By checkBoxForOffers = By.xpath("//input[@type='checkbox' and @id='optin']");
    public void

    private final By first_name = By.xpath("//input[@type='text' and @data-qa='first_name']");
    private final By last_name = By.xpath("//input[@type='text' and @data-qa='last_name']");
    public void enter_name(String firstName, String lastName) {
        scrollToView(first_name);
        sendText(first_name, firstName);

        scrollToView(last_name);
        sendText(last_name, lastName);
    }

    private final By company = By.xpath("//input[@type='text' and @data-qa='company']");
    public void enter_company(String Company) {
        scrollToView(company);
        waitForTheVisibility(company);
        sendText(company, Company);
    }

    private final By addressOne = By.xpath("//input[@type='text' and @data-qa='address']");
    private final By addressTwo = By.xpath("//input[@type='text' and @data-qa='address2']");
    public void enter_address_one(String address1) {
        scrollToView(addressOne);
        waitForTheVisibility(addressOne);
        sendText(addressOne, address1);
    }
    public void enter_address_two(String address2) {
        scrollToView(addressTwo);
        waitForTheVisibility(addressTwo);
        sendText(addressOne, address2);
    }

    private final By countryDropDown = By.xpath("//p[@class='required form-group']/select[@data-qa='country']");
    public void enter_country(String country) {
        scrollToView(countryDropDown);
        Select selectCountry = new Select(waitForTheVisibility(countryDropDown));
        selectCountry.selectByVisibleText(country);
    }

    private final By state = By.xpath("//input[@type='text' and @data-qa='state']");
    private final By city = By.xpath("//input[@type='text' and @data-qa='city']");
    private final By zipcode = By.xpath("//input[@type='text' and @data-qa='zipcode']");
    private final By phone_number = By.xpath("//input[@type='text' and @data-qa='mobile_number']");
    public void enter_state(String State) {
        scrollToView(state);
        sendText(state, State);
    }
    public void enter_city(String City) {
        scrollToView(city);
        sendText(city, City);
    }
    public void enter_zipcode(String code) {
        scrollToView(zipcode);
        sendText(zipcode, code);
    }
    public void enter_number(String number) {
        scrollToView(phone_number);
        sendText(phone_number, number);
    }

    private final By createButton = By.xpath("//button[@type='submit' and @data-qa='create-account']");
    public void click_on_button(String gen, String pass, String country, String ) {
        enter_gender();
        enter_password();
        select_by_dropdown();
        enter_name();
        enter_state();
        enter_city();
        enter_zipcode();
        enter_number();
        enter_company();
        enter_country();
        enter_address_one();
        enter_address_two();

    }

}
