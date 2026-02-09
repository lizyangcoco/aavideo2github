# Airwallex信用卡支付Java集成示例

本项目提供了一个Java示例，用于演示如何通过Airwallex Native API实现信用卡支付功能。它包含了与Airwallex API进行认证、创建支付意图、确认支付意图以及查询支付状态的核心逻辑。

## 1. 项目结构

```
my-airwallex-payment-app
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── example
                    └── airwallex
                        ├── client
                        │   ├── AirwallexApiClient.java
                        │   └── exception
                        │       └── AirwallexApiException.java
                        ├── model
                        │   ├── AuthenticationRequest.java
                        │   ├── AuthenticationResponse.java
                        │   ├── CardDetails.java
                        │   ├── ConfirmPaymentRequest.java
                        │   ├── ErrorResponse.java
                        │   ├── PaymentIntentRequest.java
                        │   ├── PaymentIntentResponse.java
                        │   └── PaymentMethod.java
                        ├── service
                        │   ├── AirwallexPaymentService.java
                        │   └── PaymentService.java
                        └── Main.java
```

## 2. 技术栈

*   **Java**: 11+
*   **Maven**: 项目管理和构建工具
*   **OkHttp**: HTTP客户端，用于与Airwallex API通信
*   **Jackson**: JSON处理库，用于序列化和反序列化请求/响应对象
*   **Lombok**: 简化POJO类的开发（可选，但推荐）
*   **SLF4J**: 日志门面，配合`slf4j-simple`作为简单实现

## 3. 设置项目

1.  **克隆或下载项目**: 将本项目代码保存到本地。
2.  **安装Maven**: 如果您的系统尚未安装Maven，请根据官方文档进行安装。
3.  **导入到IDE**: 将项目导入到您偏好的Java IDE（如IntelliJ IDEA, Eclipse）中。

## 4. 获取Airwallex API凭证

您需要一个Airwallex账户来获取API凭证（Client ID 和 API Key）。

1.  登录您的Airwallex账户。
2.  导航到开发者设置或API密钥管理页面。
3.  获取您的 **Client ID** 和 **API Key**。

**重要提示**: 请妥善保管您的API凭证，不要将其硬编码到生产代码中。建议使用环境变量或配置服务来管理。

## 5. 配置API凭证

在运行示例之前，您需要将您的Airwallex Client ID 和 API Key 配置为环境变量。在Linux/macOS系统上，您可以在终端中执行以下命令：

```bash
export AIRWALLEX_CLIENT_ID="YOUR_CLIENT_ID"
export AIRWALLEX_API_KEY="YOUR_API_KEY"
```

将 `YOUR_CLIENT_ID` 和 `YOUR_API_KEY` 替换为您的实际凭证。

## 6. 运行示例

1.  **编译项目**: 在项目根目录（`my-airwallex-payment-app`）下打开终端，执行Maven编译命令：
    ```bash
    mvn clean install
    ```
2.  **运行主类**: 编译成功后，您可以直接运行 `Main` 类：
    ```bash
    mvn exec:java -Dexec.mainClass="com.ruoyi.pay.airwallex.Main"
    ```

或者，您也可以在IDE中直接运行 `com.ruoyi.pay.airwallex.Main` 类。

**注意**: `Main.java` 中使用了测试信用卡号（Visa: `4111111111111111`）。在实际集成中，您应该使用Airwallex提供的JS SDK或Hosted Fields来安全地收集用户信用卡信息并进行Token化，以降低PCI-DSS合规性要求。本项目中的示例直接在后端构造了卡片信息，这**不适用于生产环境**。

## 7. 代码说明

*   **`AirwallexApiClient.java`**: 负责与Airwallex API进行HTTP通信。它处理认证（获取和刷新Access Token）、请求构建和响应解析。它会自动处理Access Token的过期和刷新。
*   **`PaymentService.java`**: 定义了支付相关的业务接口，包括创建、确认和查询支付意图。
*   **`AirwallexPaymentService.java`**: `PaymentService` 接口的实现类，通过 `AirwallexApiClient` 调用具体的Airwallex API。
*   **`model` 包**: 包含了与Airwallex API请求和响应对应的POJO（Plain Old Java Object）类，使用Lombok注解简化代码。
*   **`exception` 包**: 定义了 `AirwallexApiException`，用于封装Airwallex API返回的错误信息。
*   **`Main.java`**: 示例入口点，演示了如何使用 `AirwallexApiClient` 和 `PaymentService` 来完成一个信用卡支付的端到端流程。

## 8. 安全性考虑

*   **PCI-DSS**: 如果您的后端直接接收和处理信用卡号等敏感信息，您必须严格遵守PCI-DSS（支付卡行业数据安全标准）规范。使用Airwallex的JS SDK或Hosted Fields进行Token化是降低PCI-DSS合规性负担的最佳实践。
*   **API凭证**: 确保您的Client ID和API Key安全存储，不暴露在公共代码库中。
*   **Webhook验证**: 在生产环境中，您应该实现Webhook签名验证，以确保接收到的通知确实来自Airwallex，防止伪造请求。

## 9. 进一步开发

*   **前端集成**: 结合Airwallex JS SDK或Hosted Fields，实现安全的前端信用卡信息收集和Token化。
*   **Webhook处理**: 实现一个Webhook端点，接收并处理Airwallex的支付状态通知。
*   **错误处理**: 完善错误处理逻辑，向用户提供友好的错误提示。
*   **日志**: 配置更详细的日志，便于调试和问题排查。
*   **生产环境配置**: 将 `IS_SANDBOX` 设置为 `false`，并使用生产环境的API凭证和URL。
