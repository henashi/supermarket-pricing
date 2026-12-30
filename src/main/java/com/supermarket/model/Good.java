package com.supermarket.model;

import java.math.BigDecimal;
import com.supermarket.enums.Category;

/**
 * 商品类
 */
public class Good {

    /** 商品名称 */
    private final String name;

    /** 商品单价 */
    private final BigDecimal unitPrice;

    /** 商品品类 */
    private final Category category;

    /**
     * 构造商品对象
     * @param name 商品名称，不可为 null 或 空白字符
     * @param unitPrice 商品单价（元/斤），不可为 null 或 小于 0
     * @param category 商品品类，不可为 null
     */
    public Good(String name, BigDecimal unitPrice, Category category) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("商品传入名称不能为空");
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("商品传入单价为空或数值小于0");
        }
        if (category == null) {
            throw new IllegalArgumentException("商品传入类型为空");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.category = category;
    }

    /**
     * 返回商品名称
     * @return 当前商品名称
     */
    public String getName() {
        return name;
    }

    /**
     * 返回商品单价
     * @return 当前商品单价
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    /**
     * 返回商品品类
     * @return 当前商品品类
     */
    public Category getCategory() {
        return category;
    }
}
