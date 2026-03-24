package com.demoqa.pages.forms;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;

import static utilies.JavaScriptUtility.scrollToElementJS;

public class FormsPage extends HomePage {

    private By PracticeFormMenuIteam = By.xpath("//li[@id='item-0']//span[text()='Practice Form']");

    public  PracticeFormPage clickPracticeForm(){
        scrollToElementJS(PracticeFormMenuIteam);
        click(PracticeFormMenuIteam);
        return new PracticeFormPage();
    }




}
