# Fruit Supermarket Pricing

[English](README_EN.md)

基于 Java 8、Maven 与 JUnit 5 实现的超市水果计价与促销结算项目，采用面向对象设计与 TDD 测试驱动开发思路构建。

## 核心设计

- **可扩展商品模型**：抽象商品基类 `Good` 与子类 `Fruit`，配合 `Category` 品类枚举与不可变购物车项 `ShoppingCartItem`；新增水果种类无需修改任何核心计价代码。
- **高精度金额运算**：全链路使用 `BigDecimal` 运算，统一在 `CalculateConstant` 中维护默认单价、精度与舍入模式（`HALF_UP`），避免魔法值与浮点精度误差。
- **灵活的单品折扣管理**：支持动态新增、修改、移除商品折扣，覆盖换水果打折及多个水果同时打折场景。
- **可插拔整单促销策略**：结合模板方法模式与策略模式（`AbstractPricingStrategy`、`NormalPricingStrategy`、`ThresholdReductionStrategy`），在模板方法内统一处理非负金额校验与分位精度舍入，同时支持单次满减与每满减两种模式。
- **完整单元测试覆盖**：使用 JUnit 5 覆盖基础计价、单品折扣、换水果与多水果同折、新增水果扩展、满减核心边界值（`99.99 / 100.00 / 100.01 / 101.00 / 99.995 / 200.00 / 299.99 / 300.01`）及异常入参校验。

## 项目结构

```text
src
├── main/java/com/supermarket
│   ├── constants
│   │   └── CalculateConstant.java          # 计价与促销业务常量配置
│   ├── enums
│   │   └── Category.java                   # 商品品类枚举
│   ├── model
│   │   ├── Good.java                       # 通用商品基类（不可变对象）
│   │   ├── Fruit.java                      # 水果商品子类
│   │   └── ShoppingCartItem.java           # 购物车项（封装商品与购买数量）
│   ├── strategy
│   │   ├── AbstractPricingStrategy.java    # 促销策略抽象父类（模板方法）
│   │   ├── NormalPricingStrategy.java      # 默认无整单促销策略
│   │   └── ThresholdReductionStrategy.java # 满减促销策略（支持单次/每满减）
│   └── service
│       └── CalculateService.java           # 计价与促销结算服务
└── test/java/com/supermarket/service
    └── CalculateServiceTest.java           # JUnit 5 单元测试套件
```

## 运行测试

```bash
mvn test
```
