Feature: BrowserStack Article Scraper

  Scenario: Scrape, translate, and analyze articles with cross-browser validation
    Given user navigated to the website
    And user is on main page of the website
    And page text is displayed in language Spanish
    When user navigates to opinion section
    Then user fetch the first articles in the section and store in "firstFiveArticles"
    And user print each article’s title and content in Spanish from "firstFiveArticles"
    And user download the cover image of each article if available
    And user translate each title to English using Translation API and print
    And user analyze the translated titles for repeated words

