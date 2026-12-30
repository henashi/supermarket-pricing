package com.supermarket.model;

import java.math.BigDecimal;

/**
 * 购物车项类，封装选购的商品及数量
 */
public class ShoppingCartItem {
    /** 选购商品 */
    private final Good good;
    /** 选购数量 */
    private final BigDecimal num;

    /**
     * 构造购物车项对象
     * @param good 选购商品 不可为 null
     * @param num 选购数量 不可为 null 且不可小于 0
     */
    public ShoppingCartItem(Good good, Integer num) {
        if (good == null) {
            throw new IllegalArgumentException("购物车项传入商品为空");
        }
        if (num == null || num < 0) {
            throw new IllegalArgumentException("购物车项传入商品数量为空或负数");
        }
        this.good = good;
        this.num = BigDecimal.valueOf(num);
    }

    /**
     * 返回选购商品
     * @return 当前购物车项所选商品
     */
    public Good getGood() {
        return good;
    }

    /**
     * 返回选购数量
     * @return 当前购物车所选商品数量
     */
    public BigDecimal getNum() {
        return num;
    }
}
