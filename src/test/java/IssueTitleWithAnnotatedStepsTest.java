import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

public class IssueTitleWithAnnotatedStepsTest {

    WebSteps steps = new WebSteps();

    @Test
    void checkIssueTitleWithSteps() {
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));

        steps.openRepository();
        steps.openIssuesTab();
        steps.checkUrlContainsIssues();
        String issueTitle = steps.getIssueTitle();
        steps.openFirstIssue();
        steps.verifyIssueTitle(issueTitle);
    }


}
