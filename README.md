\# Gocomot UI Automation Framework



Java-based UI Automation Framework built using Selenium WebDriver, Cucumber (BDD), TestNG, Maven, Extent Reports, and Jenkins.



This framework is designed for scalable UI automation with clear separation of concerns using Page Object Model.





\## Tech Stack



\- Java 17  

\- Selenium WebDriver  

\- Cucumber BDD  

\- TestNG  

\- Maven  

\- Extent Reports  

\- Jenkins  





\## Framework Overview



This automation framework follows \*\*BDD + Page Object Model\*\* design.



\- Cucumber feature files define test scenarios  

\- Step Definitions implement test logic  

\- Page Objects contain UI interactions  

\- DriverFactory manages browser lifecycle  

\- Hooks handle setup and teardown  

\- ConfigReader manages environment configuration  

\- Utility classes provide reusable methods  

\- Extent Reports generate execution reports  





\## Prerequisites



\- Java JDK 17+

\- Maven 3+

\- Chrome Browser

\- IDE (Eclipse / IntelliJ)

\- Jenkins (for CI execution)



Verify installations:

java -version

mvn -version



Run Test Using Test Runner:



Right click `TestRunner.java` → Run as TestNG Test





\## Test Execution Flow



TestRunner → Hooks → DriverFactory → Feature Files → Step Definitions → Page Objects → Extent Reports



\## Reports



After execution, Extent HTML reports are generated inside:







