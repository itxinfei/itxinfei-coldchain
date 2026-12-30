<p align="center"><img src="docs/brand/banner.png" alt="心飞冷链 · ITXINFEI COLD CHAIN" width="100%"/></p>

<h1 align="center">心飞冷链 · 冷链物流设备监控平台</h1>

<p align="center">
  <b>设备报文自动采集 · 监控指标配置化 · 超标实时预警 · 统计分析可视化</b><br/>
  根 pom 聚合 9 个构建模块、191 个 Java 文件、36 个 Vue 页面、3 个演示端，Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-coldchain.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/mobile/"><b>📱 司机端演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/screen/"><b>📺 温控大屏演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-coldchain.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/mobile/"><b>📱 司机端演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/screen/"><b>📺 温控大屏演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-coldchain" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-coldchain/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain/members"><img src="https://gitee.com/itxinfei/itxinfei-coldchain/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-brightgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet">
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-orange">
  <img alt="Spring Cloud Alibaba" src="https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2025.1.0.0-red">
  <img alt="License" src="https://img.shields.io/badge/license-Apache--2.0-blue">
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不连接真实冷链设备；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 司机端 / 温控大屏均为 <code>admin / demo123456</code>，已预填，点登录即可进入。完整后端部署见「启动」。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞冷链是一套面向食品生鲜、医药冷链仓储与运输环节的**温湿度 / 电量设备监控与预警系统**：设备报文经 Netty 接入、Kafka 流转、Flink 实时处理，落库后由运营后台、司机端与温控大屏呈现监控指标、超标告警与统计分析。后端为 Spring Cloud 多模块工程（Nacos 注册配置、Spring Cloud Gateway 网关、MyBatis-Plus / 原生 MyBatis 持久层、MySQL + Redis + Kafka），前端为 Vue 3 + Vite + Element Plus 工程，并提供 admin / mobile / screen 三个静态演示端。

| 你关心的事 | 心飞冷链怎么解 |
| --- | --- |
| 冷链设备报文怎么接 | Netty 设备接入模块接收报文，经 Spring Kafka 进入消息链路，Flink 模块做实时处理 |
| 温湿度超标怎么预警 | 监控指标配置化，monitor / jobs 等服务支撑实时数据查询与定时任务，告警在后台与大屏呈现 |
| 仓储 / 运输数据怎么看 | 运营后台（管理）、司机端（移动）、温控大屏（可视化）三端覆盖不同角色 |
| 想先看界面又不想起后端 | `docs/demo/` 三端静态 mock（admin / mobile / screen），访问码 `itxinfei` |
| 微服务怎么拆分 | gateway / auth 式网关 + admin / user / monitor / druid / jobs / flink / netty 等领域模块，Nacos 统一注册配置 |

> 这是**冷链设备监控的学习 / 二次开发工程**，演示数据与截图来自课程 / 演示项目，不连真实冷链设备；当前根工程编译存在已知失败模块，见[边界](#边界)。

---

## 三条主线

```text
设备接入主线  冷链设备 → Netty(netty 模块,本地 yml 8186) → Spring Kafka → Flink(flink 模块,实时处理)
监控预警主线  admin(业务/系统管理) · user(用户) · monitor(实时数据) · druid(历史/时序分析) · jobs(定时任务)
              → MyBatis-Plus / 原生 MyBatis → MySQL · Redis · Kafka
展示交互主线  itxinfei-coldchain-ui(Vue3+Vite8,dev 5199) → 运营后台 admin · 司机端 mobile · 温控大屏 screen
基础治理主线  Nacos 3.3.1(注册/配置,已替代 Eureka) · Spring Cloud Gateway(WebFlux) · 各服务 Nacos 发现
```

以上为模块职责与调用关系梳理；Netty 报文协议、Kafka 主题、Flink 作业与告警规则的运行时行为需在完整中间件环境验证，见[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| 根 Maven 聚合模块 | **9 个构建模块** | admin / common / druid / flink / gateway / jobs / monitor / netty / user（根 `pom.xml` 实测，2026-12-19） |
| 启动类 | **7 个** | 含遗留 `itxinfei-coldchain-eureka`（目录保留但**不参与根构建**） |
| Java 源文件 | **191 个** | 不含 `target/`，与旧 README 记录一致，2026-12-19 实测 |
| Controller | **11 个** | `*Controller.java` 实测；数据访问以 MyBatis-Plus / 原生 MyBatis 为主 |
| 前端页面 | **36 个 `.vue`** | `itxinfei-coldchain-ui/src` 实测（旧文「35 个页面」为早期口径） |
| 在线演示端 | **3 个 + assets** | admin / mobile / screen（`docs/demo/`，均有 `index.html`） |
| 数据库脚本 | **17 张表 + 119 条 INSERT** | `sql/`：cold-admin 5 表 44 条、cold-jobs 10 表 73 条、cold-user 2 表 2 条 |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0 · MyBatis-Plus 3.5.18.1 |
| 构建验证 | **根 compile 本轮 EXIT=1** | 2026-12-19 `mvn -DskipTests compile` 在 `itxinfei-coldchain-netty` 失败（缺 spring-boot 依赖），**未通过**，详见[启动](#启动)与[边界](#边界) |

<sub>数字来自仓库源码、`pom.xml`、`package.json` 与 `sql/` 统计，是工程结构统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **冷链行业闭环** | 温湿度 / 电量等设备指标采集、阈值配置、超标预警、历史与实时统计、大屏可视化 |
| **设备接入 + 流处理** | Netty 接入设备报文，Spring Kafka 解耦，Flink 模块承担实时数据处理 |
| **微服务 + 注册配置** | Spring Cloud Gateway（WebFlux）网关，Nacos 3.3.1 统一注册与配置（已替代 Netflix Eureka） |
| **多端展示** | 运营后台、司机移动端、温控大屏三端，覆盖管理、运输与监控场景 |
| **现代前端** | Vue 3.5.46 + Vite 8.4.1 + TypeScript + Element Plus 2.14.9 + Pinia + ECharts |
| **数据存储组合** | MySQL 业务库、Redis 缓存、MyBatis-Plus / 原生 MyBatis、Druid 连接池，`cold-druid` 模块对接 Apache Druid 时序分析 |
| **可演示** | `docs/demo/` 三端静态 mock，访问码 `itxinfei`，无需后端即可浏览界面 |
| **持续集成** | `.github/workflows/ci.yml` 后端 CI 与 `deploy-cf-pages.yml` 官网部署并存 |

<details>
<summary>展开：模块职责与端口口径</summary>

| 模块 | 职责（据模块名与依赖整理） |
| --- | --- |
| `itxinfei-coldchain-gateway` | API 网关，`spring-cloud-starter-gateway-server-webflux` + Nacos 发现 |
| `itxinfei-coldchain-admin` | 业务管理 / 系统管理服务（MyBatis-Plus、Redis、MySQL、Nacos） |
| `itxinfei-coldchain-user` | 用户服务（原生 MyBatis、Druid、MySQL、Nacos） |
| `itxinfei-coldchain-monitor` | 实时数据查询 / 监控服务（MyBatis-Plus、MySQL） |
| `itxinfei-coldchain-druid` | 历史 / 时序数据分析模块（`in.zapr.druid:druidry` 客户端，对接 Apache Druid） |
| `itxinfei-coldchain-jobs` | 定时任务 / 硬件模拟相关服务（MyBatis-Plus、MySQL） |
| `itxinfei-coldchain-netty` | 设备报文接收服务（WebFlux + Spring Kafka；**当前根编译失败**） |
| `itxinfei-coldchain-flink` | 实时流处理（Flink + Kafka 连接器 + MySQL） |
| `itxinfei-coldchain-common` | 公共实体与组件（MyBatis-Plus、Druid 连接池、Redis） |
| `itxinfei-coldchain-eureka` | **遗留模块**：Netflix Eureka 注册中心，已移出根 pom 构建，目录与 `application.yml`（8001）保留 |

**端口口径（2026-12-19 实测）**：仓库 `src/main/resources` 下仅 `eureka`（8001，遗留不构建）与 `netty`（8186）有显式 `server.port`；其余服务配置走 Nacos，端口以 Nacos 配置集与启动日志为准。旧课程文档中的 8181 / 8182 / 8183 / 8184 / 8185 / 8080 / 10010 / 8000 等为历史口径，不代表当前代码实测端口。前端 Vite 开发服务端口为 **5199**（`vite.config.ts`，代理默认指向 `http://localhost:8080`）。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12 整理），数据为前端假数据，**不对接真实冷链设备与后端、非 192.168.20.88 运行环境**。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="运营后台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台</b> · 监控管理（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台窄屏" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台</b> · 窄屏布局（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="登录页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>登录页</b> · 静态演示（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="演示门户" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>演示门户</b> · 三端入口（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-coldchain.pages.dev/demo/)：`admin`（运营后台）、`mobile`（司机端）、`screen`（温控大屏），入口访问码 `itxinfei`，演示账号 `admin / demo123456` 已预填。

---

## 架构

```text
设备层   冷链温湿度 / 电量设备（报文协议需自行适配）
接入层   itxinfei-coldchain-netty（Netty 报文接收，本地 yml 8186）→ Spring Kafka
处理层   itxinfei-coldchain-flink（Flink 实时计算 / 清洗 / 告警规则）
服务层   gateway(WebFlux) · admin · user · monitor · druid · jobs
数据层   MySQL（业务库，3 个 SQL 脚本）· Redis（缓存）· Kafka（消息）· Apache Druid（时序分析，cold-druid 客户端）
治理层   Nacos 3.3.1（注册 / 配置，已替代 Eureka）· Spring Cloud Gateway
展示层   itxinfei-coldchain-ui（Vue3 + Vite8，dev 5199）→ admin / mobile / screen
```

调用主线：设备报文 → Netty → Kafka → Flink / 业务服务 → MySQL / Redis / Druid；前端经网关（开发代理默认 `localhost:8080`）访问各服务。`itxinfei-coldchain-eureka` 为课程时期注册中心遗留，根 pom 已不再聚合，当前注册中心统一为 Nacos。

---

## 技术栈

| 层 | 选型（版本以 `pom.xml` / `package.json` 实测为准） |
| --- | --- |
| 基础框架 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud **2025.1.5** · Spring Cloud Alibaba **2025.1.0.0** |
| 注册配置 / 网关 | Nacos 3.3.1（`spring-cloud-starter-alibaba-nacos-discovery`）· Spring Cloud Gateway Server WebFlux |
| 持久层 | MyBatis-Plus **3.5.18.1**（admin/common/jobs/monitor/netty，`mybatis-plus-spring-boot4-starter` + jsqlparser）· 原生 MyBatis（user，`mybatis-spring-boot-starter`） |
| 数据源 / 缓存 | Druid 连接池 1.2.28（common/user，`druid-spring-boot-4-starter`）· MySQL（`mysql-connector-j`）· Spring Data Redis |
| 消息 / 流处理 | Spring Kafka（netty）· Flink + `flink-connector-kafka`（flink 模块） |
| 时序分析 | Apache Druid 客户端 `in.zapr.druid:druidry`（`itxinfei-coldchain-druid` 模块，注意与 Druid 连接池同名不同物） |
| 设备接入 | Netty（`itxinfei-coldchain-netty`，WebFlux + Spring Kafka） |
| 前端 | Vue 3.5.46 · Vite 8.4.1 · TypeScript（vue-tsc 3.3.14）· Element Plus 2.14.9 · Pinia 4.1.0 · vue-router 5.6.0 · ECharts 5.5.1 · axios 1.7.9 |
| 前端工程 | `itxinfei-coldchain-admin`（`itxinfei-coldchain-ui`，dev 端口 5199）；仓库未固化 `.nvmrc` / `engines`，按全仓统一基线建议 Node 24.16.0 |
| 构建 / CI | Maven 多模块 · `.github/workflows/ci.yml` · 官网部署 `deploy-cf-pages.yml` |

<sub>版本取自各子模块 `pom.xml` 与 `itxinfei-coldchain-ui/package.json`（2026-12-19 实测）。根 pom 仅统一 parent 与少量属性，多数依赖声明在子模块；未在本轮逐一核实的中间件版本以子模块 pom 与 Nacos 配置为准。</sub>

---

## 启动

**前置环境**：JDK 25、Maven 3.9+、Node 24.16.0（本仓未含 `.nvmrc`，建议按全仓基线安装）、MySQL 8.x、Redis、Nacos 3.3.1、Kafka（设备 / 流处理链路）；Flink 与 Apache Druid 按实时处理 / 历史分析需要启用。

**第 1 步：准备数据库与中间件。**

1. 启动 MySQL、Redis、Nacos（Kafka / Flink / Druid 按模块需要）。
2. 依次导入 [`sql/`](sql/) 下三个脚本：`cold-user.sql`（2 表）、`cold-admin.sql`（5 表）、`cold-jobs.sql`（10 表），共 17 张表 + 119 条初始化数据。
3. 在 Nacos 中准备各服务配置集（数据源、Redis、Kafka、网关路由等）；本仓未提供统一 `docker-compose.yml`，中间件可使用内网运行环境或自行编排。

**第 2 步：构建与启动后端。**

```bash
mvn clean install        # 根目录聚合构建
```

> ⚠️ **本轮构建状态（2026-12-19 实测）**：根工程 `mvn -DskipTests compile` **EXIT=1**，失败在 `itxinfei-coldchain-netty`：`NettyServer.java` 找不到 `org.springframework.boot` 相关包（该模块 spring-boot 依赖缺失 / 未正确继承）。在修复 netty 模块依赖前，可先排除该模块验证其余服务：
>
> ```bash
> mvn -DskipTests -pl !itxinfei-coldchain-netty -am compile
> ```
>
> 微服务启动顺序以 Nacos 注册与网关路由为准（建议 gateway 与各业务服务在 Nacos 配置就绪后启动）；旧课程文档「eureka → gateway → 各服务」的顺序基于已移除的 Eureka，当前不再适用。

**第 3 步：启动前端。**

```bash
cd itxinfei-coldchain-ui
npm install
npm run dev             # Vite 开发服务，端口 5199；vite.config.ts 代理默认指向 http://localhost:8080
```

> 前端 `package.json` 未声明 `packageManager`，使用 npm 即可；若仓库存在 `pnpm-lock.yaml`，优先改用 pnpm 以保持 lockfile 一致。生产构建为 `npm run build`（`vue-tsc --noEmit && vite build`）。

**第 4 步：访问与演示。** 后端与前端启动后按 Nacos / 网关配置联调；只想看界面可直接访问[在线演示](https://itxinfei-coldchain.pages.dev/demo/)，入口访问码 `itxinfei`，`admin / demo123456` 已预填，静态演示不校验密码。

**配置替换提醒：** 数据库 / Redis / Nacos / Kafka 地址与口令、设备报文协议、告警阈值与 Druid 连接均为开发默认值，部署必须替换；不要把真实密钥与设备接入凭据提交进仓库。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（admin / mobile / screen） | [`docs/demo/`](docs/demo/) |
| 界面截图（4 张） | [`docs/screenshots/`](docs/screenshots/) |
| 数据库脚本（3 个，17 表） | [`sql/`](sql/) |
| 前端工程 | [`itxinfei-coldchain-ui/`](itxinfei-coldchain-ui/) |
| 后端 CI 工作流 | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| 官网部署工作流 | [`.github/workflows/deploy-cf-pages.yml`](.github/workflows/deploy-cf-pages.yml) |
| 商业交付方案 | [在线查看方案](docs/paid/商业交付方案-coldchain.md) · [Word 版](docs/paid/商业交付方案-coldchain.docx) |
| 贡献 / 设计 | [`CONTRIBUTING.md`](CONTRIBUTING.md) · [`DESIGN.md`](DESIGN.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 英文 README | [`README.en.md`](README.en.md) |

> 本仓 `docs/` 下无独立部署文档与本地徽章目录，旧 README 中的 Superset 安装段为课程时期历史内容，不作为当前部署依据；演示门禁二维码位于 [`docs/demo/assets/gate/qrcode.jpg`](docs/demo/assets/gate/qrcode.jpg)，仅用于静态演示门禁，不是公众号二维码。

---

## 上游来源与归属

本项目并非从零原创，包含第三方 / 公开项目成分（依据本地提交记录、包结构与代码特征核对）：

- **vue-element-admin（MIT，Copyright (c) 2018 Chong Guo）**：后台前端基座，`itxinfei-coldchain-ui/` 为其衍生。
- **传智 / 黑马（itheima）课程体系项目**：后端首提交包名 `com.itheima`，血统源自该课程项目，原始许可待核实。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **学习 / 二次开发工程，非开箱即用的生产监控系统**：`docs/demo/` 三端为静态 mock，不连真实冷链设备与后端；设备报文协议、真实告警、短信 / 推送与生产级压测均需自行补齐。
- **根工程当前编译失败**：2026-12-19 本机根 `mvn -DskipTests compile` 在 `itxinfei-coldchain-netty` 模块 EXIT=1（缺 spring-boot 依赖）；本 README 不声称全量编译通过，修复 netty 依赖或用 `-pl !itxinfei-coldchain-netty` 排除后再验证其余模块。
- **注册中心已迁移、旧模块遗留**：根 pom 注释明确 Netflix Eureka 已移除（Spring Cloud 2025.1.5 不再提供 eureka-server 坐标），统一使用 Nacos 3.3.1；`itxinfei-coldchain-eureka` 目录与 8001 端口配置保留但不参与构建，旧课程端口表（8181 / 8182 / 8183 / 8184 / 8185 / 8080 / 10010 / 8000）不代表当前实测。
- **前端工作区存在未提交重构**：截至 2026-12-19，`itxinfei-coldchain-ui` 下有 126 项未提交改动（约 104 删除 / 18 修改 / 4 新增，含旧 Vue2 工程文件删除与 `package.json` / `App.vue` 修改，Vue2 → Vue3 重构进行中）；本 README 基于当前工作区文件（Vue3 + Vite8）整理，**未触碰这些前端改动，也未提交**，最终提交状态以 `git status` 与你的审阅为准。
- **中间件依赖较重且编排缺失**：完整链路需 MySQL、Redis、Nacos、Kafka，流处理与历史分析还需 Flink、Apache Druid；本轮扫描未发现 `docker-compose.yml` / `Dockerfile`，部署需自行编排或使用内网运行环境。
- **持久层与同名模块需区分**：业务持久层为 MyBatis-Plus 3.5.18.1 与原生 MyBatis（user），连接池为 Druid 1.2.28；`itxinfei-coldchain-druid` 模块名中的 Druid 指 Apache Druid 时序数据库客户端（druidry），不是数据库连接池。
- **前端工程未固化 Node 版本**：仓库无 `.nvmrc` 与 `engines` 字段，本 README 按全仓统一基线建议 Node 24.16.0；实际可构建版本以 `package.json` 与 lockfile 为准。
- **截图与演示口径**：`docs/screenshots/` 为 2026-12 静态演示整理，`docs/demo/` 为 mock 数据，均非 192.168.20.88 运行环境；旧 README 提到的部分外链图床若失效，以仓库内 `docs/` 为准。

---

## 开源版与商业交付

本仓源码以 **Apache-2.0** 协议开源（见 [`LICENSE`](LICENSE)），可自由学习、修改与商用，但需保留版权声明与许可文件。商业方案见：[在线查看方案](docs/paid/商业交付方案-coldchain.md)　|　[下载 Word 版](docs/paid/商业交付方案-coldchain.docx)。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 监控平台 | 后台 / 司机端 / 大屏源码与静态 demo | 品牌化、大屏与移动端定制 |
| 设备接入 | Netty + Kafka 接入骨架 | 具体冷链设备协议适配、报文解析与联调 |
| 数据链路 | MySQL / Redis / Flink / Druid 模块骨架 | 时序存储、实时告警与统计报表落地 |
| 部署 | 源码与 SQL 脚本 | Nacos / Kafka / Flink / Druid 生产编排与 Nginx 部署 |
| 运维 | 自行维护 | 压测、监控、备份、升级与按年维护 |

常见合作方式：冷链监控私有化部署、设备协议对接、告警与大屏定制、多仓 / 多门店监控落地与按年维护。报价按接入设备数量、协议复杂度与部署规模算，不按仓库算；咨询写明「coldchain 商业咨询」，说清设备型号 / 协议、点位数量与部署环境，我按此出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，详见 [`LICENSE`](LICENSE)；商业定制与私有化交付请邮件联系。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- Gitee：[gitee.com/itxinfei/itxinfei-coldchain](https://gitee.com/itxinfei/itxinfei-coldchain)
- GitHub：[github.com/itxinfei/itxinfei-coldchain](https://github.com/itxinfei/itxinfei-coldchain)

---

## FAQ

**根 `mvn compile` 为什么在 netty 模块失败？**
2026-12-19 实测失败点是 `itxinfei-coldchain-netty` 的 `NettyServer.java` 找不到 `org.springframework.boot` 包，通常是该模块缺少 spring-boot-starter 依赖或依赖未正确继承。可先 `mvn -DskipTests -pl !itxinfei-coldchain-netty -am compile` 排除验证其余模块，或补齐 netty 模块依赖后再全量构建；本轮只整理 README，未修改代码。

**Eureka 还能用吗？为什么仓库里还有 eureka 目录？**
根 pom 已移除 `itxinfei-coldchain-eureka` 模块（Spring Cloud 2025.1.5 不再提供 Netflix Eureka server 坐标），注册中心统一为 Nacos 3.3.1；`itxinfei-coldchain-eureka` 目录与 8001 配置仅作历史保留，不参与 `mvn` 构建，不要按旧教程启动它。

**`cold-druid` 模块和 Druid 连接池是一回事吗？**
不是。`itxinfei-coldchain-druid` 依赖 `in.zapr.druid:druidry`，是 Apache Druid 时序分析数据库的 Java 客户端，用于历史 / 时序数据查询；common / user 模块里的 `druid-spring-boot-4-starter` 才是阿里巴巴 Druid 数据库连接池（1.2.28）。

**前端开发端口和代理是多少？**
`itxinfei-coldchain-ui` 执行 `npm run dev` 后监听 **5199**（`vite.config.ts` 中 `host: 0.0.0.0`），开发代理默认转发到 `http://localhost:8080`；若网关实际端口不同，需同步修改 `vite.config.ts` 的 proxy target。

**演示账号为什么是 `admin / demo123456`？**
静态演示站三端（admin / mobile / screen）均预填 `admin / demo123456`，仅用于前端 mock 登录，不校验真实密码；接入后端后以数据库与认证服务的账号体系为准。

**为什么仓库没有 `.nvmrc` 和本地徽章目录？**
本仓前端未固化 Node 版本（无 `.nvmrc` / `engines`），README 按全仓统一基线建议 Node 24.16.0；头部徽章沿用 shields.io 外链，`docs/badges/` 本地徽章目录暂缺，后续可与其他仓库统一补齐。

**前端工作区那 126 项 D/M 改动是什么？**
截至本轮侦察，`itxinfei-coldchain-ui` 下有大量未提交的删除 / 修改（旧 Vue2 工程的 babel、postcss、`src/api/*.js` 等被删除，`package.json`、`App.vue` 被修改），呈现 Vue2 → Vue3 + Vite 的重构状态。本轮只重写 README，未触碰这些文件，也未提交；请在审阅 README 时一并确认前端重构改动的去留。

**这套系统能直接接真实冷链设备吗？**
它提供 Netty + Kafka + Flink 的接入骨架与监控界面，但具体设备厂商协议（报文格式、编码、鉴权）需要适配，真实告警、存储、推送与生产部署需自行补齐并做端到端验收。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）。后端改动后在根目录执行 `mvn -DskipTests clean compile`（当前 netty 模块存在已知编译问题，可先用 `-pl !itxinfei-coldchain-netty -am` 排除），前端改动在 `itxinfei-coldchain-ui` 执行 `npm run build`（含 `vue-tsc` 类型检查）。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞冷链 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · MyBatis-Plus 3.5.18.1 · Apache-2.0</sub></p>