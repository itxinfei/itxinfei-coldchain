# 参与贡献

欢迎为 itxinfei-coldchain 提 Issue 和 Pull Request。

## 提交 Issue

- 说明问题场景、复现步骤、期望行为与实际行为。
- 缺陷请附环境信息（JDK、Spring Boot 版本、涉及的服务模块）。
- 功能建议请说明要解决的具体冷链监控问题。

## 提交 Pull Request

1. Fork 仓库，从 `master` 切出功能分支，如 `feat/alarm-rule`。
2. 代码风格与现有模块保持一致，公共组件放 `cold-common`。
3. 提交信息用中文，格式 `type: 简述`（type 取 feat / fix / refactor / docs / chore）。
4. PR 描述写清改了哪些服务、为什么改、怎么验证。

## 本地验证

```bash
mvn clean install
```

按 README「启动命令」依次起注册中心、网关与各业务服务，验证改动的链路能跑通再提交 PR。

## 约定

- 不提交包含真实账号、密钥、内网地址的配置。
- 版本变更以部署手册基线为准，不在 PR 里自行升降中间件版本。
