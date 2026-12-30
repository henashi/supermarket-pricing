package com.supermarket.strategy;

import com.supermarket.constants.CalculateConstant;
import java.math.BigDecimal;

/**
 * 促销策略抽象类
 */
public abstract class AbstractPricingStrategy {

    /**
     * 执行实际促销策略
     * @param amount 促销计价前合计金额
     * @return 促销计价结算后金额
     */
    protected abstract BigDecimal doApply(BigDecimal amount);

    /**
     * 促销策略模板方法
     * @param amount 促销计价前合计金额
     * @return 促销计价结算后金额
     */
    public final BigDecimal apply(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("优惠策略传入金额非法");
        }

        // 先进行小数点后两位精度四舍五入，然后执行策略
        amount = amount.setScale(CalculateConstant.SCALE, CalculateConstant.ROUNDING_MODE);
        // 执行策略后再次执行两位精度四舍五入
        return doApply(amount).setScale(CalculateConstant.SCALE, CalculateConstant.ROUNDING_MODE);
    }
}
