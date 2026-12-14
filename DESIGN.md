# 心飞冷链设计规范

适用范围：`itxinfei-coldchain/itxinfei-coldchain-ui`（Vue 2.6 + Element UI 2.9 + webpack）。

## 1. 定位

冷链仓储与运输监控。使用者是仓管、调度与质检，核心诉求是"温度、时效、批次"三件事不出错。

设计优先级：

1. 温度异常、超时、批次到期三类风险在列表里必须比正常数据更显眼。
2. 同屏信息密度优先，表格不追求留白。
3. 操作可逆性：出入库、销毁、放行属于关键动作，必须有确认与操作痕迹。

## 2. 令牌现状

主色取自 `src/styles/element-variables.scss`：

```scss
$--color-primary: #1890ff;
```

这是本仓唯一被显式覆盖的品牌色，其余色值走 Element UI 默认变量。**以 `element-variables.scss` 为真源**：

| 语义 | 变量 | 值 |
| --- | --- | --- |
| 品牌主色 | `$--color-primary` | `#1890ff` |
| 成功 | `$--color-success` | Element 默认 `#67c23a` |
| 警告 | `$--color-warning` | Element 默认 `#e6a23c` |
| 危险 | `$--color-danger` | Element 默认 `#f56c6c` |
| 正文 / 次要 | `$--color-text-primary` / `$--color-text-regular` | Element 默认 |
| 分割线 | `$--border-color-base` | Element 默认 |
| 圆角 | `$--border-radius-base` | 4 |

新增语义色必须先加进 `element-variables.scss`，再在页面引用；不允许页面直接写 `#1890ff`。

## 3. 间距与字号

- 间距 4 的倍数：面板内边距 12，面板间 12，工具栏控件 8，表单行 16。
- 字号 12 辅助 / 13 表格正文 / 14 区块标题 / 16 页面标题；不使用 20 以上，除非温度、库容这类关键读数。
- 温度数值统一保留一位小数，`font-variant-numeric: tabular-nums`。

## 4. 组件约定

- 表格：`size="small"`、`border`，列宽 `min-width`；批次、品名、温区、温度、时效、状态、操作七类信息按此顺序，不做花式合并成多行。
- 温度列：超阈值用 `$--color-danger` 文本 + 红色标签，正常值用正文色，不给正常值上绿底。
- 出入库单：新建走独立路由页（字段多，弹窗放不下），提交前显示汇总行。
- 危险动作：销毁、强制放行、作废单据使用 `type="danger"` 并二次确认，确认框写明批次号与数量。
- 状态文案：待入库 / 在库 / 待出库 / 已出库 / 已销毁；温度状态：正常 / 偏高 / 偏低 / 失联。

## 5. 禁止

- 页面写裸色值与裸 px 间距（走 `element-variables.scss` 与 scss 变量）。
- 用颜色区分非风险信息（正常温度不上色）。
- 弹窗里塞超过 12 个字段。
- 新增 `!important` 覆盖 Element UI 内部结构。

## 6. 验收

1. `npm run build` 通过。
2. 入库单、出库单、库存、温度曲线四页在 1366 与 1920 宽度下无横向溢出。
3. 温度超阈值时，列表、详情、曲线三处状态一致。
4. 危险动作在列表与详情页均需二次确认，且确认文案包含对象标识。