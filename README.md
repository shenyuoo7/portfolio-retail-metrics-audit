# 零售净销售额与跨月退款核算系统

面向零售财务月结，将销售订单和退款凭证关联，支持按原销售月追溯调整或按退款发生月冲减。给定同一统计月，两套口径可分别计算并解释净额差异。

## 核算一笔跨月退款

运行环境为 JDK 17。

```sh
java portfolio/NetSales.java
```

合成订单中，10 月售出 129.90 元，11 月销售 89.00 元并两次传入同一张 29.90 元退款凭证。11 月两种口径分别算得 89.00 元和 59.10 元。

## 实现与文档

- [查看核心源码 · NetSales.java](portfolio/NetSales.java)
- [DataAgent 业务实现](data-agent-management/src/main/java/com/alibaba/cloud/ai/dataagent/service/nl2sql/Nl2SqlServiceImpl.java)
- [接口、输入格式与示例](portfolio/README.md)

## 开源组件与许可

DataAgent 提供指标查询与问数服务。 [DataAgent 固定版本](https://github.com/spring-ai-alibaba/DataAgent/tree/27e7baa85db868a7364a977031f8f705d5988f1c) · [构建文档](README.upstream.md) · [许可说明](LICENSE)
