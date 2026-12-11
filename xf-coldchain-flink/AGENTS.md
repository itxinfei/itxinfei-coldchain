# 项目规则

本项目遵守本机统一的 AI 开发规则集，真源只有一处：
C:\Users\itxinfei\.aiglobal\.rulesync\rules（入口 `CLAUDE.md`，另有 `frontend.md` / `java.md` / `python.md` / `git-workflow.md` / `document-control.md` / `copyright.md`）

- 开工前先读真源入口 `CLAUDE.md`，按其中「执行路由」判断哪些能直接做、哪些要先问。
- 改规则：改真源 → 跑 pwsh ~/.aiglobal/sync-rules.ps1。不要手改本文件。
- 本文件只内联最容易被忽略的 UI 约束，其余不在此重复，避免和真源漂移。

## UI 硬约束（全局注入）

> 本节由 agent-kit/init-project.ps1 从 ~/.aiglobal/.rulesync/rules/CLAUDE.md 第 7、8 节注入。
> 改规则请改真源后重新分发，不要手改本节。工具链：~/.aiglobal/ui-kit/（体检 audit.py、安装 init.ps1）。

### UI 硬约束（细则）
设计 skill（design-taste-frontend / baoyu-design 等）只定视觉方向，替代不了下面三条铁律；多套设计理念在场时以项目根 `DESIGN.md` 为准。impeccable / hallmark / ui-ux-pro-max 显式 `/` 调用，同一任务只用一个。

#### 7.1 三条铁律（不可协商）
1. 只用 token，不写字面量：颜色 `var(--brand)`、间距 `var(--space-4)`、圆角 `var(--radius-md)`。禁止裸 `#F74346`、`padding: 18px`、`border-radius: 10px`，禁止模板里写 `style="..."`。**例外：token 定义文件本身（`tokens.*`、`variables.*`、`theme/*`、`src/style(s)/`）允许字面量**，与 stylelint 守卫的放行范围一致。
2. 不跟组件库打架：TDesign 覆盖 `--td-*`、Element Plus 覆盖 `--el-*`；禁止新增 `:deep()` 穿透和 `!important`。组件不满足需求就在项目内包一层，不在页面里硬压。
3. 先规范后页面：项目根没有 `DESIGN.md` 就先建，没有规范不许写页面。

#### 7.2 动手前 30 秒
- 读项目根 `DESIGN.md`；不存在就 `pwsh ~/.aiglobal/ui-kit/init.ps1 -Project <项目路径>` 生成骨架。
- 体检：`python ~/.aiglobal/ui-kit/audit.py <项目路径>`；得分 <60 说明存量脏，只改当前这一屏，禁止顺手全局重构。

#### 7.3 写完必查
- `npx stylelint "src/**/*.{vue,less}"`：本次新增的裸值与 `!important` 必须为 0。
- 五态齐全：空态、加载态、错误态、超长文本、超多数据。
- 同一动作全站一个名字（「保存」就是「保存」，不混「确定/提交/确认」）。
- playwright 截桌面 + 手机宽度各一张，看过再交付。

#### 7.4 AI 味禁止清单
渐变文字、紫蓝渐变按钮、毛玻璃、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超过两层、左侧彩色竖条当强调、所有元素同一个圆角、编造数据冒充真实、「现代化/简洁/优雅」空话、「以上就是…」式结尾。

#### 7.5 自适应布局（防右侧裁切）
- 断点看 CSS 视口 `window.innerWidth`，不认显示器物理分辨率。Win11 150% 缩放下 1920 物理屏只有 1280 CSS 宽，别按物理分辨率判断。
- `>=1280` 侧栏菜单必须完整常显，只有 `<1280` 才允许折叠成图标栏且汉堡可手动展开。禁止为表格挤掉导航。
- 布局链每层都能收缩：flex 主列 `flex: 1 1 0; width: 0; min-width: 0; max-width: 100%`；内容区与页面根 `width: 100%; max-width: 100%; min-width: 0`。
- grid 一律 `repeat(n, minmax(0, 1fr))`；grid/flex 子项补 `min-width: 0`。
- 表格先做列宽预算：各列 min-width 之和 + 单元格 padding + 边框 ≤ 最小支持视口下的内容区宽。超预算按顺序处理：合并从属字段为双行主副信息 → 下沉详情抽屉 → 减列。禁止把列压到文字截断，禁止靠横向滚动把操作列甩出屏幕。
- `el-table` 每列 min-width 是硬下限，总和超了照样溢出；操作列不默认 `fixed="right"`（会盖住下方列）。
- 验收按 1280 / 1366 / 1440 / 1920 四档，各看 125% / 150% 缩放：`document.body.scrollWidth <= window.innerWidth`；`table.scrollWidth === table.clientWidth`；最后一列右边界不超出容器；表头不换行、无隐藏列。截图右边缘裁切或被按钮遮挡一律不算通过。
- 门禁：`node "$HOME/.aiglobal/ui-kit/layout-gate/audit.mjs" --config ui-layout.json`，FAIL 不许交付。
- 弹窗正文禁止底部横向滚动条：`.ant-modal-body { overflow-x: clip }`。弹窗宽度按内容分级，不要为消滚动条一味加宽。
- 禁止只用 `overflow: hidden` 罩溢出，先修宽度链，罩只能兜底。

#### 7.6 样式与组件守卫（存量基线）
- stylelint 只抓裸色、裸 px、裸字号、圆角、间距、`!important`，违规按「文件 + 规则 + 该行声明」生成指纹，基线内放行，新增即失败。
- 范式内联 `style=` 与直写 `<el-table>` 的数量只降不升，能复用列表组件就走组件。
- 基线是债务清单不是许可证：清一页下调一次；禁止用 `--update-baseline` 把新违规洗成存量。

#### 7.7 整屏页垂直居中（登录 / 404 / 空态）
- 全屏分栏（左品牌右表单）时两栏各自独立居中：栏内内容用 flex/grid 居中（`justify-content: center` 或 `place-self: center`）。
- 禁止 `position: absolute` 硬顶坐标（`top: 44%; margin-top: -100px` 这类）——字号或内容一变就偏。
- 内容块写 `min-height` + 自适应，禁止写死 `height: 440px`——多租户、验证码、语言切换任何开关打开就会溢出被裁。
- 居中容器外面再包一层 `margin-block: auto` 的内层：空间为正自动均分居中，为负回落顶部，不会被裁。
- 矮屏 `@media (max-height: 760px)` 收紧间距与装饰，不缩字号。
- 验收：Playwright 量 `getBoundingClientRect()`，内容块中心 = 所属栏中心，误差 ≤ 2px；1920×1080 / 1440×900 / 1366×768 / 390×844 四档都量，「看着还行」不算过。
- 模板复制到新项目必须重新量（事故留档：心飞呼叫左栏内容下空 470px；xfqx 表单偏低 40px 且内容一多就溢出）。

### 8. 冻结快照（支付技术栈锁定 + 版本基线指针）
改 pom 版本、改支付接入、改中间件镜像 tag 前：先读 `~/.aiglobal/.rulesync/rules/版本基线.md`（全局规则目录，含支付技术栈锁定），按其中的指针到 `D:\MyCode\部署手册-中间件与数据.md` §2 / §2.3 实测，不凭记忆、不按其他组件版本号类推。改完跑 `sync-rules.ps1` 分发。
