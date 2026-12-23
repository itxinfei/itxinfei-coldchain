# 项目规则

本项目遵守本机统一的 AI 开发规则集，真源只有一处：
C:\Users\itxinfei\.aiglobal\.rulesync\rules（入口 `CLAUDE.md`）

专题规则（同在真源目录，按需读，别凭记忆）：

- `版本基线.md` — 冻结快照：支付技术栈锁定 + 技术栈版本基线
- `agent-orchestration.md` — Agent 编排（所有 AI 编码工具通用）
- `async.md` — 并发 / 异步 / Virtual Thread 规范
- `bug-fix.md` — Bug 修复标准流程
- `copyright.md` — 文件头署名注释
- `demo-gate-detail.md` — 演示门禁细则：接入 / 清单 / 排障
- `demo-gate.md` — 心飞演示站门禁统一规范
- `document-control.md` — 文档生成控制
- `frontend.md` — 前端规范（Vue 3 + TS + Vite，移动端统一 uni-app）
- `git-workflow.md` — Git 工作流
- `i18n.md` — 国际化（i18n）规范
- `java.md` — Java 规范
- `jvm-tuning.md` — JVM 体积与启动优化规范
- `logging.md` — 日志规范
- `monolith.md` — 单体版与微服务版双形态同步（心飞物流TMS）
- `python.md` — Python 规范 (合并版)
- `readme-optimization.md` — README 优化指南
- `shell.md` — Shell / PowerShell 脚本规范
- `sql.md` — SQL 专项约束（MyBatis + MySQL）
- `static-site-demo.md` — 心飞系列静态站建设规范（官网 + 演示站 + App 演示）
- `static-site-deploy.md` — 静态站部署：Cloudflare Pages 规范
- `static-site-detail.md` — 静态站细则：技术路线 / 发布 / 坑 / 官网改造 / CF 部署

## UI 硬约束（全局注入）

> 本节由 agent-kit/init-project.ps1 从 ~/.aiglobal/.rulesync/rules/CLAUDE.md 第 7、8 节注入。
> 改规则请改真源后重新分发，不要手改本节。工具链：~/.aiglobal/ui-kit/（体检 audit.py、安装 init.ps1）。

### UI 硬约束（细则）
设计 skill 只定视觉方向，替代不了三条铁律；多套设计理念在场以项目根 `DESIGN.md` 为准；同一任务只用一个显式 `/` 调用的设计 skill。

#### 7.1 三条铁律
1. 只用 token 不写字面量：颜色 `var(--brand)`、间距 `var(--space-4)`、圆角 `var(--radius-md)`；禁裸 `#F74346`/`padding: 18px`/`border-radius: 10px`，禁模板 `style="..."`。例外：token 定义文件（`tokens.*`/`variables.*`/`theme/*`/`src/style(s)/`）允许字面量。
2. 不跟组件库打架：TDesign 覆盖 `--td-*`、Element Plus 覆盖 `--el-*`；禁新增 `:deep()` 与 `!important`，组件不够用就在项目内包一层。
3. 先规范后页面：项目根没 `DESIGN.md` 先建，没规范不许写页面。

#### 7.2–7.3 动笔前后
动手前：读项目根 `DESIGN.md`（没有先 `pwsh ~/.aiglobal/ui-kit/init.ps1` 生成），体检 `audit.py` 得分 <60 只改当前这屏禁全局重构。写完必查：`npm run ui:check`（守卫配置 `stylelint.ui-guard.*`，按存量基线比较）本次新增裸值与 `!important` 为 0；五态齐全（空/加载/错误/超长/超多）；同一动作全站一个名字；playwright 截桌面+手机各一张看过再交付。

#### 7.4 AI 味禁止清单
渐变文字、紫蓝渐变按钮、毛玻璃、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超两层、左侧彩色竖条当强调、所有元素同一圆角、编造数据、「现代化/简洁/优雅」空话、「以上就是…」式结尾。

#### 7.5–7.7 布局与居中硬约束
断点看 `window.innerWidth`（Win11 150% 缩放下 1920 物理屏只有 1280 CSS 宽）；`>=1280` 侧栏完整常显。布局链每层可收缩（flex `flex: 1 1 0; min-width: 0`，grid `repeat(n, minmax(0,1fr))`）。表格先做列宽预算，超预算按「合并副字段→下沉抽屉→减列」处理，禁文字截断与横向滚动甩操作列；`el-table` 操作列不默认 `fixed="right"`。验收四档 1280/1366/1440/1920 × 125%/150% 缩放：`scrollWidth <= innerWidth`、`table.scrollWidth === table.clientWidth`；FAIL 不许交付（门禁 `layout-gate/audit.mjs`）。弹窗正文 `.ant-modal-body { overflow-x: clip }`，禁只用 `overflow: hidden` 罩溢出。
整屏分栏两栏各自独立居中（flex/grid），禁 `position: absolute` 硬顶坐标、禁写死 `height: 440px`（用 min-height + 自适应），居中容器外包 `margin-block: auto` 内层；验收 Playwright 量内容块中心 = 栏中心，误差 ≤2px，四档都量。模板复制到新项目必须重新量（事故留档：心飞呼叫左栏空 470px、心飞权限表单偏低 40px）。完整代码模板与案例见 `frontend.md`「整屏页与分栏页必须真居中」。

### 8. 冻结快照
改 pom 版本、支付接入、中间件镜像 tag 前：读 `~/.aiglobal/.rulesync/rules/版本基线.md`（全局规则目录，含支付技术栈锁定），按指针到 `D:\MyCode\部署手册-中间件与数据.md` §2/§2.3 实测，不凭记忆、不按其他组件版本号类推。改完跑 sync-rules.ps1 分发。

# 9. 双形态同步（微服务 ↔ 单体）
心飞物流TMS 有两套部署形态：微服务版（`D:\MyCode\itxinfei-logistics`，11 服务 + 网关 8760）与单体版（`D:\MyCode\itxinfei-logistics-monolith`，单进程 8080）。**微服务新增的每一个功能，单体版必须有同等能力；两边只允许差部署形态，不允许差功能。**

动手细节读同目录 `monolith.md`（BFF 类名前缀、配置类排除、页面入口、网关前缀、三端产物构建），同步后按其中「验收」逐项跑，缺一项算没做完。

## 文档入口（全局注入）

> 若项目根存在 `.ai/ENTRY.md`，开工前先读它：按任务类型给路由表、列禁读史料清单、定冲突裁决顺序（定案 > 规格 > 字典 > 接口 > 代码）。
> 不要遍历 `docs/` 全目录找资料；`docs/需求文档/_archive/`、`docs/new/`、`docs/architecture/` 是史料，禁止作为实现依据。
> 机器可读契约在 `.ai/contracts/`（如 `schema.sql`），按需 grep 定位，不要通读全文。
