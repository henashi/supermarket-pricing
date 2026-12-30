package com.supermarket.service;

import com.supermarket.constants.CalculateConstant;
import com.supermarket.model.Fruit;
import com.supermarket.model.ShoppingCartItem;
import com.supermarket.strategy.ThresholdReductionStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 计价服务测试类
 */
public class CalculateServiceTest {

    private CalculateService calculateService;

    private Fruit apple;

    private Fruit strawberry;

    private Fruit mango;

    /** 测试类属性赋值方法 */
    @BeforeEach
    void setUp() {
        calculateService = new CalculateService();
        apple = new Fruit(CalculateConstant.APPLE_NAME, CalculateConstant.APPLE_PRICE);
        strawberry = new Fruit(CalculateConstant.STRAWBERRY_NAME, CalculateConstant.STRAWBERRY_PRICE);
        mango = new Fruit(CalculateConstant.MANGO_NAME, CalculateConstant.MANGO_PRICE);
    }

    /** 验证购买指定数量苹果和草莓合计金额 */
    @CsvSource({
            "0, 0, 0.00",
            "2, 3, 55.00",
            "10, 5, 145.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1} -> expected={2}")
    void shouldCalculateExpectedResult_whenBuyingAppleAndStrawberry(int appleWeight,
                                                                    int strawberryWeight,
                                                                    String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight)
        );
        BigDecimal actual = calculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果合计金额 */
    @CsvSource({
            "0, 0, 0, 0.00",
            "2, 3, 2, 95.00",
            "10, 5, 1, 165.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2} -> expected={3}")
    void shouldCalculateExpectedResult_whenBuyingAppleAndStrawberryAndMango(int appleWeight,
                                                                            int strawberryWeight,
                                                                            int mangoWeight,
                                                                            String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        BigDecimal actual = calculateService.calculate(cart);
        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，并对草莓进行打折时的合计金额 */
    @CsvSource({
            "0, 0, 0, Strawberry, 0.8, 0.00",
            "2, 3, 2, Strawberry, 0.8, 87.20",
            "10, 5, 1, Strawberry, 0.8, 152.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, discountGood={3}, discount={4} -> expected={5}")
    void shouldCalculateExpectedResult_whenBuyingAppleAndStrawberryAndMangoWithDiscount(int appleWeight,
                                                                                        int strawberryWeight,
                                                                                        int mangoWeight,
                                                                                        String discountGood,
                                                                                        String discount,
                                                                                        String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        calculateService.putDiscount(discountGood, new BigDecimal(discount));
        BigDecimal actual = calculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，设置草莓折扣、移除草莓的折扣并设置苹果的折扣后的合计金额 */
    @CsvSource({
            "0, 0, 0, Strawberry, 0.8, Apple, 0.9, 0.00",
            "2, 3, 2, Strawberry, 0.8, Apple, 0.9, 93.40",
            "10, 5, 1, Strawberry, 0.8, Apple, 0.9, 157.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, discountGood={3}, discount={4}, newDiscountGood={5}, newDiscount={6} -> expected={7}")
    void shouldCalculateExpectedResult_whenBuyingFruitsWithDiscountChange(int appleWeight,
                                                                          int strawberryWeight,
                                                                          int mangoWeight,
                                                                          String discountGood,
                                                                          String discount,
                                                                          String newDiscountGood,
                                                                          String newDiscount,
                                                                          String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        calculateService.putDiscount(discountGood, new BigDecimal(discount));
        BigDecimal removed = calculateService.removeDiscount(discountGood);
        assertEquals(new BigDecimal(discount), removed);
        calculateService.putDiscount(newDiscountGood, new BigDecimal(newDiscount));
        BigDecimal actual = calculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，并对多个水果同时进行打折时的合计金额 */
    @CsvSource({
            "0, 0, 0, Strawberry, 0.8, Apple, 0.9, 0.00",
            "2, 3, 2, Strawberry, 0.8, Apple, 0.9, 85.60",
            "10, 5, 1, Strawberry, 0.8, Apple, 0.9, 144.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, discountGood={3}, discount={4}, anotherDiscountGood={5}, anotherDiscount={6} -> expected={7}")
    void shouldCalculateExpectedResult_whenBuyingFruitsWithMultiDiscount(int appleWeight,
                                                                          int strawberryWeight,
                                                                          int mangoWeight,
                                                                          String discountGood,
                                                                          String discount,
                                                                          String anotherDiscountGood,
                                                                          String anotherDiscount,
                                                                          String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        calculateService.putDiscount(discountGood, new BigDecimal(discount));
        calculateService.putDiscount(anotherDiscountGood, new BigDecimal(anotherDiscount));
        BigDecimal actual = calculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，添加新水果葡萄并对葡萄进行打折时的合计金额 */
    @CsvSource({
            "0, 0, 0, 0, Grape, 0.8, 0.00",
            "2, 3, 2, 1, Grape, 0.8, 107.00",
            "10, 5, 1, 4, Grape, 0.8, 213.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, grape={3}, discountGood={4}, discount={5} -> expected={6}")
    void shouldCalculateExpectedResult_whenBuyingNewFruitWithDiscount(int appleWeight,
                                                                      int strawberryWeight,
                                                                      int mangoWeight,
                                                                      int grapeWeight,
                                                                      String discountGood,
                                                                      String discount,
                                                                      String expectedTotal) {
        Fruit grape = new Fruit("Grape", BigDecimal.valueOf(15));
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight),
                new ShoppingCartItem(grape, grapeWeight)
        );
        calculateService.putDiscount(discountGood, new BigDecimal(discount));
        BigDecimal actual = calculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，并执行单次满减策略时的合计金额 */
    @CsvSource({
            "0, 0, 0, false, 0.00",
            "2, 3, 2, false, 95.00",
            "10, 5, 1, false, 155.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, stackable={3} -> expected={4}")
    void shouldCalculateExpectedResult_whenBuyingFruitsWithReduction(int appleWeight,
                                                                     int strawberryWeight,
                                                                     int mangoWeight,
                                                                     boolean stackable,
                                                                     String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        CalculateService strategyCalculateService = new CalculateService(new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, CalculateConstant.REDUCTION, stackable));
        BigDecimal actual = strategyCalculateService.calculate(cart);
        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定数量苹果、草莓和芒果，对草莓进行打折，并执行 每满减 策略时的合计金额 */
    @CsvSource({
            "0, 0, 0, Strawberry, 0.8, true, 0.00",
            "2, 3, 2, Strawberry, 0.8, true, 87.20",
            "20, 5, 1, Strawberry, 0.8, true, 212.00"
    })
    @ParameterizedTest(name = "apple={0}, strawberry={1}, mango={2}, discountGood={3}, discount={4}, stackable={5} -> expected={6}")
    void shouldCalculateExpectedResult_whenBuyingFruitsWithDiscountAndReduction(int appleWeight,
                                                                                int strawberryWeight,
                                                                                int mangoWeight,
                                                                                String discountGood,
                                                                                String discount,
                                                                                boolean stackable,
                                                                                String expectedTotal) {
        List<ShoppingCartItem> cart = Arrays.asList(
                new ShoppingCartItem(apple, appleWeight),
                new ShoppingCartItem(strawberry, strawberryWeight),
                new ShoppingCartItem(mango, mangoWeight)
        );
        CalculateService strategyCalculateService = new CalculateService(new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, CalculateConstant.REDUCTION, stackable));
        strategyCalculateService.putDiscount(discountGood, new BigDecimal(discount));
        BigDecimal actual = strategyCalculateService.calculate(cart);

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证购买指定金额执行单次满减策略与每满减核心边界值 */
    @CsvSource({
            "99.99, false,  99.99",
            "100.00, false, 90.00",
            "100.01, false, 90.01",
            "101.00, false, 91.00",
            "200.00, false, 190.00",
            "99.995, false, 90.00",
            "200.00, true, 180.00",
            "300.01, true, 270.01",
            "299.99, true, 279.99"
    })
    @ParameterizedTest(name = "amount={0}, stackable={1} -> expected={2}")
    void shouldCalculateExpectedResult_whenResultNearBoundary(String amount,
                                                              boolean stackable,
                                                              String expectedTotal) {
        ThresholdReductionStrategy strategy = new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, CalculateConstant.REDUCTION, stackable);
        BigDecimal actual = strategy.apply(new BigDecimal(amount));

        assertEquals(new BigDecimal(expectedTotal), actual);
    }

    /** 验证向计价服务传入 null 是否正常返回 0.00 */
    @Test
    void shouldCalculateExpectedResult_whenNullCart() {
        BigDecimal actual = calculateService.calculate(null);
        assertEquals(BigDecimal.ZERO.setScale(CalculateConstant.SCALE, CalculateConstant.ROUNDING_MODE), actual);
    }

    /** 验证向计价服务传入空列表，是否正常返回 0.00 */
    @Test
    void shouldCalculateExpectedResult_whenEmptyCart() {
        List<ShoppingCartItem> cart = new ArrayList<>();
        BigDecimal actual = calculateService.calculate(cart);
        assertEquals(BigDecimal.ZERO.setScale(CalculateConstant.SCALE, CalculateConstant.ROUNDING_MODE), actual);
    }

    /** 验证异常参数情况是否正常抛出非法参数异常 */
    @Test
    void shouldThrowException_whenArgumentsAreInvalid() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new Fruit(null, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Fruit("", BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Fruit(" ", BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Fruit(CalculateConstant.APPLE_NAME, null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Fruit(CalculateConstant.APPLE_NAME, BigDecimal.valueOf(-1))),
                () -> assertThrows(IllegalArgumentException.class, () -> new ShoppingCartItem(null, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ShoppingCartItem(apple, -1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ShoppingCartItem(apple, null)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.calculate(Collections.singletonList(null))),
                () -> assertThrows(IllegalArgumentException.class, () -> new CalculateService(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(null, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount("", BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(" ", BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(CalculateConstant.APPLE_NAME, null)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(CalculateConstant.APPLE_NAME, BigDecimal.valueOf(-0.1))),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(CalculateConstant.APPLE_NAME, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> calculateService.putDiscount(CalculateConstant.APPLE_NAME, BigDecimal.valueOf(1.1))),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(null, CalculateConstant.REDUCTION, CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(BigDecimal.ZERO, CalculateConstant.REDUCTION, CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(BigDecimal.valueOf(-1), CalculateConstant.REDUCTION, CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, null, CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, BigDecimal.ZERO, CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, BigDecimal.valueOf(-1), CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, BigDecimal.valueOf(101), CalculateConstant.STACKABLE)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, CalculateConstant.REDUCTION, CalculateConstant.STACKABLE).apply(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ThresholdReductionStrategy(CalculateConstant.THRESHOLD, CalculateConstant.REDUCTION, CalculateConstant.STACKABLE).apply(BigDecimal.valueOf(-1)))
        );
    }
}
