import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class IssueTitleWithLambdaStepsTest {

    private static final String BASE_URL = "https://github.com";
    private static final String REPOSITORY = "qa-guru/qa_guru_14_10";
    private static final String ISSUES_TAB = "#issues-tab";
    private static final String ISSUE_TITLE_SELECTOR = ".IssuePullRequestTitle-module__ListItemTitle_1--FWLq8";
    private static final String ISSUE_BODY_SELECTOR = ".HeaderViewer-module__VerifiedHTMLBox--_DgIv";

    @Test
    void checkIssueTitleWithLambda() {
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));

        Allure.step("Открыть репозиторий", () -> open(BASE_URL + "/" + REPOSITORY));
        Allure.step("Открыть вкладку Issues", ()-> $(ISSUES_TAB).click() );
        Allure.step("Проверить корректность url", ()-> webdriver().shouldHave(urlContaining("/issues")));
        Allure.step("Получить название первой Issue", () -> { String issueTitle = $(ISSUE_TITLE_SELECTOR).getText();
            Allure.step("Открыть Issue с заголовком: " + issueTitle, () -> $(ISSUE_TITLE_SELECTOR).click());
            Allure.step("Проверить, что внутри Issue отображается тот же заголовок", () -> $(ISSUE_BODY_SELECTOR).shouldHave(text(issueTitle))
            );
        });
    }
}
