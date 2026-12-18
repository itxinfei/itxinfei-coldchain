<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI COLD CHAIN" width="100%"/></p>

<h1 align="center">心飞冷链 · 冷链物流设备监控平台</h1>

<p align="center">
  <b>设备报文自动采集 · 监控指标配置化 · 超标实时预警 · 统计分析可视化</b><br/>
  12 个 Maven 模块、191 个 Java 文件、35 个前端页面、3 个演示端；Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-coldchain/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/mobile/"><b>📱 司机端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/screen/"><b>📺 温控大屏演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-coldchain.pages.dev/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/mobile/"><b>📱 司机端演示</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/screen/"><b>📺 温控大屏演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-coldchain" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-coldchain/releases">Releases</a>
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

<p align="center"><sub>演示站为静态 mock 数据，不连接真实冷链设备；访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 司机端 / 温控大屏均为 <code>admin / demo123456</code>，已预填，点登录即可进入。完整后端部署见「启动命令」。GitHub Pages 为备用镜像。</sub></p>

---

> **心飞冷链（itxinfei-coldchain，旧代号 xf-coldchain）**：原学习项目「冰眼冷链」经品牌化改造与 Spring Boot 4.0.10 + JDK 25 升级后的心飞为你飞系列项目。

## 一、项目介绍
心飞冷链物流设备监控系统，是一款应用于食品生鲜、医药冷链的仓储、运输环节中针对温度、湿度、电量等进行监控、预警和统计分析的系统。实现了冷链监控环节的数据采集自动化、监控指标配置化、预警通知自动化、统计分析可视化，从而提升了生鲜、药品仓储、运输的安全管控水平，增强了企业对业务各环节的管理和控制。

因为在冷链物资流转过程中，对物资的生产、运输、存储、销售时的温度、湿度等各种指标要求比较高，为了减轻人工成本、提高设备检测的可靠性，需要专门的软件系统来进行系统化、自动化操作。

心飞冷链物流设备监控系统是一款应用于对食品、药品冷链仓储、运输的环节中针对温度、湿度、电量等进行监控、预警和统计分析的系统。
实现了冷链监控环节的：

- 数据采集自动化
- 监控指标配置化
- 预警通知自动化
- 统计分析可视化

从而提升了生鲜、药品仓储、运输的安全管控水平，增强了政府、企业对业务各环节的了解和管理。

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 冷链温湿度靠人工抄表，成本高还不可靠 | Netty 接收设备报文，采集自动化 |
| 指标阈值写死在代码里，改一次发一次版 | 监控指标配置化，改配置即可 |
| 温度超标没人及时知道 | 预警通知自动化，Flink 实时处理 + 任务调度 |
| 历史数据查不动、看不出趋势 | Druid 查历史 + Superset 统计分析可视化 |

## 关键数字

以下来自仓库源码与「微服务拆分」清单，是工程结构统计，不是性能压测数据：

- **12 个 Maven 模块**：admin / common / druid / eureka / flink / front / gateway / jobs / monitor / netty / ui / user（其中 front 为前台相关 Java 模块，ui 为前端工程）
- 端口覆盖 **8000–10010**：网关 8080、注册中心 8001、设备报文 10010、前台 8000
- 技术栈：**JDK 25 / Maven 3.9+ / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**，实时处理用 Flink
- 源码规模：**191 个 Java 文件、35 个 Vue 页面、17 张数据表**（cold-admin 5 + cold-jobs 10 + cold-user 2）

## 二、项目截图
### 1、系统用例图

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103630_d143b566_800553.png "屏幕截图.png")

### 2、任务流程图

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103650_bdf1fd98_800553.png "屏幕截图.png")

### 3、数据流程图

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103707_487891f6_800553.png "屏幕截图.png")

###4、系统架构图 

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103609_77a6ce43_800553.png "屏幕截图.png")

### 5、技术架构图

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103756_08cb8093_800553.png "屏幕截图.png")

### 6、物理部署图

![输入图片说明](https://images.gitee.com/uploads/images/2020/1010/103814_dbd2081e_800553.png "屏幕截图.png")

## 三、微服务拆分

```
cold
├── cold-user 8185 # 用户服务
├── cold-admin 8181 # 业务管理、系统管理服务
└── cold-common # 对象实体、公共组件
└── cold-monitor 8183 # 实时数据查询
└── cold-druid 8182 # 历史数据查询
└── cold-eureka  8001 # Spring cloud服务注册中心
└── cold-gateway 8080 # Spring cloud网关
└── cold-flink # 实时数据处理
└── cold-jobs 8184 # 分布式任务调度（硬件模拟）
└── cold-netty-server 10010 # 设备报文接收服务
cold-ui 8000 # 前台页面
```

## 启动命令

后端为多模块 Maven 工程（JDK 25 / Maven 3.9+），按注册中心 → 网关 → 各业务服务顺序启动：

```bash
mvn clean install                  # 根目录构建所有模块
# 依次启动 cold-eureka(8001) → cold-gateway(8080) → cold-user/admin/monitor/druid/jobs

# 设备报文接收：cold-netty-server(10010)；实时处理：cold-flink；前台：cold-ui(8000)
```

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">
</div>

<p align="center"><sub>演示入口页</sub></p>

## 边界

- 这是冷链设备监控的学习 / 改造项目，演示数据与截图来自原课程项目，不连真实冷链设备。
- 未做生产级压测与安全审计，接真实设备前请自行补齐。
- 部分图床图片为外链，若失效以仓库内文档为准。

## 四、安装部署

docker安装软件
- docker run --name superset -d -p 7088:8088 -v /opt/docker/superset:/home/superset amancevice/superset
初始化superset数据库
- docker exec -it superset superset db upgrade
初始化superset
- docker exec -it superset superset init
设置用户名和密码， 密码设置为： admin123
- docker exec -it superset fabmanager create-admin --app superset

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="wechat-qr.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-coldchain.md)　|　[下载 Word 版](docs/paid/商业交付方案-coldchain.docx)
- 咨询与报价：itxinfei@gmail.com
