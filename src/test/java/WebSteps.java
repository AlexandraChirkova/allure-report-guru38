import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class WebSteps {

    private static final String BASE_URL = "https://github.com";
    private static final String REPOSITORY = "qa-guru/qa_guru_14_10";
    private static final String ISSUES_TAB = "#issues-tab";
    private static final String ISSUE_TITLE_SELECTOR = ".IssuePullRequestTitle-module__ListItemTitle_1--FWLq8";
    private static final String ISSUE_BODY_SELECTOR = ".HeaderViewer-module__VerifiedHTMLBox--_DgIv";

    @Step("Открыть страницу репозитория {REPOSITORY}")
    public void openRepository() {
        open(BASE_URL + "/" + REPOSITORY);
    }

    @Step("Перейти на вкладку Issues")
    public void openIssuesTab() {
        $(ISSUES_TAB).click();
    }

    @Step("Проверить, что URL содержит '/issues'")
    public void checkUrlContainsIssues() {
        webdriver().shouldHave(urlContaining("/issues"));
    }

    @Step("Получить заголовок первой Issue")
    public String getIssueTitle() {
        return $(ISSUE_TITLE_SELECTOR).getText();
    }

    @Step("Открыть Issue по заголовку")
    public void openFirstIssue() {
        $(ISSUE_TITLE_SELECTOR).click();
    }

    @Step("Проверить, что внутри Issue отображается тот же заголовок")
    public void verifyIssueTitle(String expectedTitle) {
        $(ISSUE_BODY_SELECTOR).shouldHave(text(expectedTitle));
    }
}
