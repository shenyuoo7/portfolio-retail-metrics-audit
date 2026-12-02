# 零售净销售额与跨月退款核算系统

面向零售财务月结，将销售订单和退款凭证关联，支持按原销售月追溯调整或按退款发生月冲减。给定同一统计月，两套口径可分别计算并解释净额差异。

**[查看核心源码 · `NetSales.java`](portfolio/NetSales.java)**

## 快速运行

在本仓库根目录运行。环境要求：JDK 17。

```sh
java portfolio/NetSales.java
```

## 验证范围

合成订单中，10 月售出 129.90 元，11 月销售 89.00 元并两次传入同一张 29.90 元退款凭证。11 月两种口径分别算得 89.00 元和 59.10 元。

[输入格式、接口说明与更多用法](portfolio/README.md)

## 接口与来源

本仓库包含 DataAgent 工程快照，本页介绍的实现位于 `portfolio/`。[原工程说明](README.upstream.md) · [来源与对应版本](portfolio/UPSTREAM.md)
