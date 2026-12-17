<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI COLD CHAIN" width="100%"/></p>

<h1 align="center">ITXINFEI COLD CHAIN · Cold-Chain Logistics Equipment Monitoring Platform</h1>

<p align="center">
  <b>Automated device telemetry · Configurable thresholds · Real-time alerts · Visual analytics</b><br/>
  12 Maven modules, 191 Java files, 35 frontend pages, 3 demo portals; Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-coldchain/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/mobile/"><b>📱 Driver Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-coldchain/demo/screen/"><b>📺 Monitoring Screen Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-coldchain.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/mobile/"><b>📱 Driver Demo</b></a> ·
  <a href="https://itxinfei-coldchain.pages.dev/demo/screen/"><b>📺 Monitoring Screen Demo</b></a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to real cold-chain devices. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / driver / monitoring-screen portals all use <code>admin / demo123456</code>, prefilled — just click login. Full backend deployment follows "Local startup". GitHub Pages is the backup mirror.</sub></p>

---

ITXINFEI Cold Chain (itxinfei-coldchain, legacy code xf-coldchain) is a series project of the ITXINFEI family, rebranded from the learning project "冰眼冷链" and upgraded to Spring Boot 4.0.10 + JDK 25.

## Project introduction

The platform monitors temperature, humidity and battery level in food-fresh and pharmaceutical cold-chain warehousing and transport, providing alerting and statistical analysis. It automates data collection, makes monitoring thresholds configurable, automates alerts, and visualises statistics — improving safety control over fresh-food and drug storage and transport.

### Pain points and solutions

| Pain point | Solution |
|---|---|
| Manual temperature/humidity reading is costly and unreliable | Netty receives device telemetry; collection is automated |
| Thresholds hard-coded and require a release to change | Configurable monitoring indicators; change config only |
| Temperature excursions go unnoticed | Automated alerts; Flink real-time processing + scheduled jobs |
| Historical data is slow and hard to read | Druid historical queries + Superset visual analytics |

## Key numbers

The figures below come from the repository source and the microservice split; they are structure/version statistics, not load-test data:

- **12 Maven modules**: admin / common / druid / eureka / flink / front / gateway / jobs / monitor / netty / ui / user (`front` is a frontend-related Java module; `ui` is the web frontend)
- Ports cover **8000–10010**: gateway 8080, registry 8001, device telemetry 10010, frontend 8000
- Stack: **JDK 25 / Maven 3.9+ / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**, Flink for real-time processing
- Source scale: **191 Java files, 35 Vue pages, 17 tables** (cold-admin 5 + cold-jobs 10 + cold-user 2)

## Microservice split

```
cold
├── cold-user 8185        # user service
├── cold-admin 8181       # business / system admin service
├── cold-common           # entities and common components
├── cold-monitor 8183     # real-time data query
├── cold-druid 8182       # historical data query
├── cold-eureka 8001      # Spring Cloud service registry
├── cold-gateway 8080     # Spring Cloud gateway
├── cold-flink            # real-time data processing
├── cold-jobs 8184        # distributed scheduled jobs (hardware simulation)
├── cold-netty-server 10010 # device telemetry receiver
└── cold-ui 8000          # frontend pages
```

## Local startup

The backend is a multi-module Maven project (JDK 25 / Maven 3.9+). Build all modules at the root, then start registry → gateway → business services in order:

```bash
mvn clean install                  # build all modules at the root
# start cold-eureka(8001) → cold-gateway(8080) → cold-user/admin/monitor/druid/jobs

# device telemetry: cold-netty-server(10010); real-time processing: cold-flink; frontend: cold-ui(8000)
```

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow-screen adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow-screen adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login page" width="100%">
</div>

<p align="center"><sub>Admin console · Login page</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry portal" width="100%">
</div>

<p align="center"><sub>Demo entry portal</sub></p>

## Deployment notes

The repository documents a Superset analytics container (Docker):

```bash
docker run --name superset -d -p 7088:8088 -v /opt/docker/superset:/home/superset amancevice/superset
docker exec -it superset superset db upgrade
docker exec -it superset superset init
# create admin user (password admin123 in the original course notes):
docker exec -it superset fabmanager create-admin --app superset
```

## Boundaries and limitations

- This is a learning / refactoring project for cold-chain device monitoring; demo data and screenshots come from the original course project and do not connect to real cold-chain devices.
- No production-grade load test or security audit has been performed; supplement them before connecting real devices.
- Some architecture/use-case diagrams are external image-host links (Gitee uploads); if a link fails, rely on the documents in the repository.
- The project is for learning and secondary-development reference.

## License

Released under the Apache License 2.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=9yLlyD1dRBL97xmBKw43zRt0-6xg8ohb)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
