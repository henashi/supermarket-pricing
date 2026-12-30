package com.supermarket.model;

import com.supermarket.enums.Category;
import java.math.BigDecimal;

/**
 * 水果商品类
 */
public class Fruit extends Good {

    /**
     * 水果商品类构造方法
     * @param name 水果名称
     * @param unitPrice 水果单价（元/斤）
     */
    public Fruit(String name, BigDecimal unitPrice) {
        super(name, unitPrice, Category.FRUIT);
    }

}
