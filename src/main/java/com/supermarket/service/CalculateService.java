package com.supermarket.service;

import com.supermarket.constants.CalculateConstant;
import com.supermarket.model.ShoppingCartItem;
import com.supermarket.strategy.AbstractPricingStrategy;
import com.supermarket.strategy.NormalPricingStrategy;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 计价与促销结算服务类
 */
public class CalculateService {

    /** 折扣商品与折扣比例存储容器 */
    private final Map<String, BigDecimal> discountMap = new HashMap<>(CalculateConstant.INIT_CAPACITY);

    /** 促销策略 */
    private final AbstractPricingStrategy pricingStrategy;

    /**
     * 构造默认计价服务（默认采用正常收费策略，无整单满减）。
     */
    public CalculateService() {
        this(new NormalPricingStrategy());
    }

    /**
     * 构造计价服务
     * @param strategy 促销策略
     */
    public CalculateService(AbstractPricingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("传入策略参数为空");
        }
        this.pricingStrategy = strategy;
    }

    /**
     * 计价及促销结算方法
     * @param shoppingCart 选购商品及数量列表
     * @return 最终结算金额
     */
    public BigDecimal calculate(List<ShoppingCartItem> shoppingCart) {
        if (shoppingCart == null || shoppingCart.isEmpty()) {
            return BigDecimal.ZERO.setScale(CalculateConstant.SCALE, CalculateConstant.ROUNDING_MODE);
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (ShoppingCartItem shoppingCartItem : shoppingCart) {
            if (shoppingCartItem == null || shoppingCartItem.getGood() == null || shoppingCartItem.getGood().getName() == null) {
                throw new IllegalArgumentException("传入购物车商品数据有误");
            }
            BigDecimal discount = discountMap.getOrDefault(shoppingCartItem.getGood().getName(), BigDecimal.ONE);
            sum = shoppingCartItem.getGood().getUnitPrice().multiply(shoppingCartItem.getNum()).multiply(discount).add(sum);
        }

        return pricingStrategy.apply(sum);
    }

    /**
     * 向映射表存放折扣商品及对应折扣
     * @param name 折扣商品名称，不可为 null 且 不可空白
     * @param discount 折扣比例，不可为 null 且不可大于 1 且不可小等于 0
     */
    public void putDiscount(String name, BigDecimal discount) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("传入折扣商品名称有误");
        }
        if (discount == null || discount.compareTo(BigDecimal.ONE) > 0 || discount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("传入折扣商品折扣有误");
        }
        discountMap.put(name, discount);
    }

    /**
     * 移除映射表中折扣商品及折扣比例
     * @param name 被移除商品名称
     * @return 被移除商品折扣，映射表没有目标商品则返回 null
     */
    public BigDecimal removeDiscount(String name) {
        return discountMap.remove(name);
    }
}
