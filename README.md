# Apple Pay Automation (Java + Appium)

This repository explains how to automate Apple Pay flows on real iOS public devices hosted on LambdaTest, using Java and Appium.

Apple Pay automation is supported only on real iOS devices and requires specific LambdaTest capabilities to enable Apple Pay simulation.

## Supported Devices

Before proceeding, it's essential to know which devices support Apple Pay automation. You can check the list of supported devices on LambdaTest here:

- [Supported Devices for Apple Pay Automation](https://www.lambdatest.com/support/docs/apple-pay-auto/#supported-devices)

## Prerequisites

Before running the test, ensure the following:

- A valid LambdaTest account with Username and Access Key
- Java 8 or higher installed
- Appium Java Client
- Selenium dependencies
- JSON library (org.json)

## Required Capabilities

The following capabilities are required to enable Apple Pay automation on LambdaTest:

```java
DesiredCapabilities capabilities = new DesiredCapabilities();
HashMap<String, Object> ltOptions = new HashMap<>();

ltOptions.put("w3c", true);
ltOptions.put("platformName", "ios");
ltOptions.put("deviceName", "iPhone 15");
ltOptions.put("platformVersion", "17");
ltOptions.put("isRealMobile", true);

ltOptions.put("build", "ApplePayAuto");
ltOptions.put("video", true);
ltOptions.put("visual", true);
ltOptions.put("network", true);
ltOptions.put("devicelog", true);

ltOptions.put("appium:nativeWebTap", true);

// Apple Pay specific capabilities
ltOptions.put("applePay", true);
ltOptions.put("applePayCardType", new String[] { "discover" });

capabilities.setCapability("lt:options", ltOptions);
```
## Apple Pay Capability Details

| Capability          | Description                                          |
| ------------------- | ---------------------------------------------------- |
| applePay            | Enables Apple Pay simulation                         |
| applePayCardType    | Specifies the card type (discover, visa, mastercard) |
| appium:nativeWebTap | Required for native tap interactions on iOS          |

## Running the Test

### Prerequisites for Running the Test

You can check the installation of Java and Maven by running the following commands in your terminal:

```java
java -version
mvn -version
```
If these are not installed, please do get Java and Maven installed.

### Installing Dependencies

- Clone the Repository: First, clone the repository containing the code.
```java
git clone https://github.com/Inderjeet0007/java-apple-pay-automation.git
cd java-apple-pay-automation 
```
- Add Dependencies: The `pom.xml` file already includes the necessary dependencies for Appium, Selenium, TestNG, and other required libraries.
- Install Dependencies: Run the following Maven command to install the necessary dependencies:
```java
mvn clean install 
```
This will download all the dependencies listed in the `pom.xml` and prepare your project for execution.

### Run the Test

Once all dependencies are installed, you can run the test using the following Maven command:
```java
mvn clean compile exec:java
```

## Test Flow Overview

This test automates the following Apple Pay flow:

1. Launch Mobile Safari on a real iOS device
2. Navigate to the Apple Pay demo website
3. Perform a native tap on the Apple Pay button
4. Confirm the Apple Pay payment
5. Enter the device passcode to authorize payment

For a more detailed workflow of automating Apple Pay in your test, refer to the following:
- [Apple Pay Workflow in Automation Test](https://www.lambdatest.com/support/docs/apple-pay-auto/#apple-pay-workflow-in-automation-test)

## Confirm Apple Pay Payment

After the Apple Pay sheet is displayed, confirm the payment using LambdaTest’s Apple Pay executor:

```java
JSONObject json = new JSONObject();
json.put("confirmPayment", true);

((JavascriptExecutor) driver).executeScript("lambda-applepay", json);
```

## Enter Device Passcode

Once the payment is confirmed, enter the passcode to complete the transaction:

```java
new Actions(driver).sendKeys("123456").perform();
```

The passcode used here is a test passcode provided by LambdaTest for Apple Pay simulation.

