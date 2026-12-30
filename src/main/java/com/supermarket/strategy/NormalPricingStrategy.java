package com.supermarket.strategy;

import java.math.BigDecimal;

/**
 * 默认不促销策略
 */
public class NormalPricingStrategy extends AbstractPricingStrategy {
    /**
     * 执行默认不促销策略
     * @param amount 促销计价前合计金额
     * @return 促销计价后结算金额
     */
    @Override
    protected BigDecimal doApply(BigDecimal amount) {
        return amount;
    }
}
