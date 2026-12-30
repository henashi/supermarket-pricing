package com.supermarket.strategy;

import java.math.BigDecimal;

/**
 * 满减促销策略
 */
public class ThresholdReductionStrategy extends AbstractPricingStrategy {

    /**
     * 满减门槛金额（元）
     */
    private final BigDecimal threshold;

    /**
     * 满足门槛后优惠金额（元）
     */
    private final BigDecimal reduction;

    /**
     * 是否开启叠加满减（false：单次满减；true：每满减）
     */
    private final boolean stackable;

    /**
     * 构造满减策略对象
     * @param threshold 满减门槛
     * @param reduction 满减优惠金额
     * @param stackable 是否开启叠加满减
     */
    public ThresholdReductionStrategy(BigDecimal threshold, BigDecimal reduction, boolean stackable) {
        if (threshold == null || threshold.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("满减策略传入满减门槛为空或小等于0");
        }
        if (reduction == null || reduction.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("满减策略传入扣减金额为空或小等于0");
        }
        if (reduction.compareTo(threshold) > 0) {
            throw new IllegalArgumentException("满减策略传入扣减金额大于满减金额");
        }
        this.threshold = threshold;
        this.reduction = reduction;
        this.stackable = stackable;
    }

    /**
     * 执行满减策略
     * @param amount 满减前合计金额
     * @return 满减后结算金额
     */
    @Override
    protected BigDecimal doApply(BigDecimal amount) {
        BigDecimal time = BigDecimal.ZERO;
        if (stackable) {
            time = amount.divideToIntegralValue(threshold);
        }
        else if (amount.compareTo(threshold) >= 0) {
            time = BigDecimal.ONE;
        }
        return doReduction(amount, time);
    }

    /**
     * 按照满减叠加次数结算金额
     * @param amount 满减前合计金额
     * @param time 满减叠加次数
     * @return 满减后最终结算金额
     */
    private BigDecimal doReduction(BigDecimal amount, BigDecimal time) {
        return amount.subtract(reduction.multiply(time));
    }
}
