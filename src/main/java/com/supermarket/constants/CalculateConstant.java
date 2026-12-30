package com.supermarket.constants;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 计价与促销业务常量类
 */
public final class CalculateConstant {

    /** 默认金额舍入模式（四舍五入） */
    public static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    /** 默认保留小数位数 */
    public static final int SCALE = 2;

    /** 默认 Map 初始容量 */
    public static final int INIT_CAPACITY = 16;

    /** 苹果商品名称 */
    public static final String APPLE_NAME = "Apple";

    /** 草莓商品名称 */
    public static final String STRAWBERRY_NAME = "Strawberry";

    /** 芒果商品名称 */
    public static final String MANGO_NAME = "Mango";

    /** 苹果默认单价（元/斤） */
    public static final BigDecimal APPLE_PRICE = BigDecimal.valueOf(8);

    /** 草莓默认单价（元/斤） */
    public static final BigDecimal STRAWBERRY_PRICE = BigDecimal.valueOf(13);

    /** 芒果默认单价（元/斤） */
    public static final BigDecimal MANGO_PRICE = BigDecimal.valueOf(20);

    /** 默认满减门槛 */
    public static final BigDecimal THRESHOLD = BigDecimal.valueOf(100);

    /** 默认满减优惠金额 */
    public static final BigDecimal REDUCTION = BigDecimal.valueOf(10);

    /** 默认满减策略：满足门槛金额时，结算减免优惠金额 */
    public static final boolean STACKABLE = false;

    private CalculateConstant() {
    }
}
