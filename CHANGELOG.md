# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: user 模块移除 Boot2/3 线 mybatis-spring-boot-starter，druid 统一为 druid-spring-boot-4-starter
- fix: gson内联版本对齐2.14.0
- fix(docs): 官网内容对齐真实仓库（9 模块 + Nacos）
- fix: netty 模块补 spring-boot-starter，恢复可编译
- fix: 冷链三红线依赖升级（log4j1→log4j2 / shiro 1.4→2.2.1 / fastjson 1.2.47→2.0.66）
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 清理代码中的他人署名，统一为 itxinfei
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- refactor: 清理 commons-lang 2.6 死属性并对齐 commons-io 2.22.0
- chore: 前端依赖去 ^/~，钉精确版本
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- refactor(ui): 前端工程由 vue-cli 迁移到 vite，移除 babel/postcss 与环境配置
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- docs: 补 .github issue/PR 模板（+bug/feat/pr）

### 其它

- rules: 子模块 AGENTS.md 按规则源刷新


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - refactor: 统一作者署名为 itxinfei - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - feat(analytics): 官网接入 Cloudflare Web Analytics 双轨埋点 - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18） - docs: 补齐商业交付文档入库并放行 docs/paid - docs: 增加商业交付方案（在线可读版 + Word 版）并补 README 入口 - chore(coldchain): 历史日志移出版本库（本地保留，gitignore 已覆盖） - chore: 同步 AGENTS 并接入 ui-kit 样式守卫
