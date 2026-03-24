package part3_4.com.demoqa.tests.part3.forms;

import com.demoqa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class RadioButtonTest extends BaseTest {

    @Test
    public void testRadioButton() {
        var formsPage = homePage.goToForms().clickPracticeForm();
        formsPage.clickFemalRadioButton();
        boolean isFemaleRadioButtonselected = formsPage.isFemaleSelected();
        Assert.assertTrue(isFemaleRadioButtonselected,"\nFemale Radio Button is Not Selected \n");

    }


}
