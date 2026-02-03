package com.project.design;

import com.project.design.domain.aggregate.ProductInfoAggregate;
import com.project.design.domain.entity.Comment;
import com.project.design.domain.entity.Product;
import com.project.design.domain.entity.Recommend;
import com.project.design.domain.entity.Stock;
import com.project.design.domain.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * API测试类，用于演示不同CompletableFuture使用模式
 *
 * 本测试类展示了多种使用CompletableFuture进行异步编程的方式，
 * 包括同步调用、基本异步、并行执行、结果聚合、链式调用等模式。
 *
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 16:41
 * @phone 15524322169
 */
@Slf4j
public class ApiTest {



    /**
     * 测试同步获取商品信息
     *
     * 演示同步调用方式：依次调用ProductService的各个方法获取商品相关信息，
     * 计算总耗时并输出结果。
     *
     * @throws InterruptedException 如果线程被中断
     */
    @Test
    public void test01() throws InterruptedException {

        long start = System.currentTimeMillis();
        ProductService productService = new ProductService();
        Long productId = 1L;
        Product product = productService.getProductById(productId);
        Comment commentByProductId = productService.getCommentByProductId(productId);
        Stock stockByProductId = productService.getStockByProductId(productId);
        Recommend recommendProduct = productService.getRecommendProduct(productId);

        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();
        productInfoAggregate.setProductId(productId);
        productInfoAggregate.setProduct(product);
        productInfoAggregate.setComment(commentByProductId);
        productInfoAggregate.setStock(stockByProductId);
        productInfoAggregate.setRecommend(recommendProduct);

        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }


    /**
     * 测试基本异步获取商品信息（使用get()方法等待结果）
     *
     * 使用CompletableFuture.supplyAsync创建多个异步任务，
     * 通过get(2, TimeUnit.SECONDS)等待每个任务完成并获取结果。
     * 这种方式会阻塞直到每个任务完成或超时。
     *
     * @throws Exception 如果执行过程中发生异常或超时
     */
    @Test
    public void test02() throws Exception {
        long start = System.currentTimeMillis();

        ProductService productService = new ProductService();
        Long productId = 1L;
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        });
        CompletableFuture<Comment> commentCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getCommentByProductId(productId);

        });

        CompletableFuture<Stock> stockCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getStockByProductId(productId);

        });

        CompletableFuture<Recommend> recommendCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getRecommendProduct(productId);
        });

        Product product = productCompletableFuture.get(2, TimeUnit.SECONDS);
        Comment commentByProductId = commentCompletableFuture.get(2, TimeUnit.SECONDS);
        Stock stockByProductId = stockCompletableFuture.get(2, TimeUnit.SECONDS);
        Recommend recommendProduct = recommendCompletableFuture.get(2, TimeUnit.SECONDS);


        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();
        productInfoAggregate.setProductId(productId);
        productInfoAggregate.setProduct(product);
        productInfoAggregate.setComment(commentByProductId);
        productInfoAggregate.setStock(stockByProductId);
        productInfoAggregate.setRecommend(recommendProduct);

        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }

    /**
     * 测试使用join()方法等待异步结果
     *
     * 与test02类似，但使用join()方法等待任务完成。
     * join()与get()类似，但不会抛出受检异常。
     * 这种方式会阻塞直到所有任务完成。
     *
     * @throws Exception 如果执行过程中发生异常
     */
    @Test
    public void test03() throws Exception {
        long start = System.currentTimeMillis();

        ProductService productService = new ProductService();
        Long productId = 1L;
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        });
        CompletableFuture<Comment> commentCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getCommentByProductId(productId);

        });

        CompletableFuture<Stock> stockCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getStockByProductId(productId);

        });

        CompletableFuture<Recommend> recommendCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getRecommendProduct(productId);
        });

        Product product = productCompletableFuture.join();
        Comment commentByProductId = commentCompletableFuture.join();
        Stock stockByProductId = stockCompletableFuture.join();
        Recommend recommendProduct = recommendCompletableFuture.join();


        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();
        productInfoAggregate.setProductId(productId);
        productInfoAggregate.setProduct(product);
        productInfoAggregate.setComment(commentByProductId);
        productInfoAggregate.setStock(stockByProductId);
        productInfoAggregate.setRecommend(recommendProduct);

        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }


    /**
     * 测试异步获取商品信息聚合数据
     * 使用CompletableFuture实现多个商品相关信息的并行查询，并将结果聚合到ProductInfoAggregate对象中
     */
    @Test
    public void test04() throws Exception {
        long start = System.currentTimeMillis();

        // 创建自定义线程池
        ExecutorService executor = Executors.newFixedThreadPool(4);

        ProductService productService = new ProductService();
        Long productId = 1L;

        // 异步获取商品基本信息
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        },executor);

        // 异步获取商品评论信息
        CompletableFuture<Comment> commentCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getCommentByProductId(productId);

        },executor);

        // 异步获取商品库存信息
        CompletableFuture<Stock> stockCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getStockByProductId(productId);

        }, executor);




        // 异步获取商品推荐信息
        CompletableFuture<Recommend> recommendCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getRecommendProduct(productId);
        }, executor);

        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();

        // 处理商品基本信息异步结果
        productCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setProduct(result);
            } else {
                log.error("获取商品基本信息失败", exception);
            }
        });

        // 处理商品评论信息异步结果
        commentCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setComment(result);
            } else {
                log.error("获取商品评论信息失败", exception);
            }
        });

        // 处理商品库存信息异步结果
        stockCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setStock(result);
            } else {
                log.error("获取商品库存信息失败", exception);
            }
        });

        // 处理商品推荐信息异步结果
        recommendCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setRecommend(result);
            } else {
                log.error("获取商品推荐信息失败", exception);
            }
        });

        CompletableFuture<Void> allTasks = CompletableFuture.allOf(
                productCompletableFuture,
                commentCompletableFuture,
                stockCompletableFuture,
                recommendCompletableFuture
        );

        allTasks.join();


        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }


    /**
     * 测试链式异步调用（thenApply）
     *
     * 演示CompletableFuture的链式调用：一个任务的完成触发下一个任务的执行。
     * 这种方式创建了任务之间的依赖关系，类似于流水线处理。
     *
     * @throws InterruptedException 如果线程被中断
     */
    @Test
    public void test05() throws InterruptedException {
        long start = System.currentTimeMillis();

        ProductService productService = new ProductService();
        Long productId = 1L;
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        });
        CompletableFuture<Comment> commentCompletableFuture = productCompletableFuture.thenApply(product->{
            return productService.getCommentByProductId(productId);
        });

        CompletableFuture<Stock> stockCompletableFuture =commentCompletableFuture.thenApply(result     -> {
            return productService.getStockByProductId(productId);

        });

        CompletableFuture<Recommend> recommendCompletableFuture = stockCompletableFuture.thenApply(status -> {
            return productService.getRecommendProduct(productId);
        });

        Product product = productCompletableFuture.join();
        Comment commentByProductId = commentCompletableFuture.join();
        Stock stockByProductId = stockCompletableFuture.join();
        Recommend recommendProduct = recommendCompletableFuture.join();


        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();
        productInfoAggregate.setProductId(productId);
        productInfoAggregate.setProduct(product);
        productInfoAggregate.setComment(commentByProductId);
        productInfoAggregate.setStock(stockByProductId);
        productInfoAggregate.setRecommend(recommendProduct);

        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }


    /**
     * 测试异步获取商品信息聚合数据（使用自定义线程池）
     *
     * 与test04类似，但使用自定义线程池执行异步任务。
     * 使用whenComplete处理每个异步任务的完成结果，并通过allOf等待所有任务完成。
     *
     * @throws InterruptedException 如果线程被中断
     */
    @Test
    public void test06() throws InterruptedException {
        long start = System.currentTimeMillis();

        // 创建自定义线程池
        ExecutorService executor = Executors.newFixedThreadPool(4);

        ProductService productService = new ProductService();
        Long productId = 1L;

        // 异步获取商品基本信息
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        },executor);

        // 异步获取商品评论信息
        CompletableFuture<Comment> commentCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getCommentByProductId(productId);

        },executor);

        // 异步获取商品库存信息
        CompletableFuture<Stock> stockCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getStockByProductId(productId);

        }, executor);




        // 异步获取商品推荐信息
        CompletableFuture<Recommend> recommendCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getRecommendProduct(productId);
        }, executor);

        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();

        // 处理商品基本信息异步结果
        productCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setProduct(result);
            } else {
                log.error("获取商品基本信息失败", exception);
            }
        });

        // 处理商品评论信息异步结果
        commentCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setComment(result);
            } else {
                log.error("获取商品评论信息失败", exception);
            }
        });

        // 处理商品库存信息异步结果
        stockCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setStock(result);
            } else {
                log.error("获取商品库存信息失败", exception);
            }
        });

        // 处理商品推荐信息异步结果
        recommendCompletableFuture.whenComplete((result, exception) -> {
            if (Objects.isNull(exception)) {
                productInfoAggregate.setRecommend(result);
            } else {
                log.error("获取商品推荐信息失败", exception);
            }
        });

        CompletableFuture<Void> allTasks = CompletableFuture.allOf(
                productCompletableFuture,
                commentCompletableFuture,
                stockCompletableFuture,
                recommendCompletableFuture
        );

        allTasks.join();


        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }

    /**
     * 测试并行异步获取商品信息（使用默认线程池）
     *
     * 使用CompletableFuture.supplyAsync创建多个并行任务，
     * 通过join()等待所有任务完成，然后聚合结果。
     * 这是最基本的并行异步模式。
     *
     * @throws InterruptedException 如果线程被中断
     */
    @Test
    public void test07() throws InterruptedException {
        long start = System.currentTimeMillis();

        ProductService productService = new ProductService();
        Long productId = 1L;
        CompletableFuture<Product> productCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getProductById(productId);

        });
        CompletableFuture<Comment> commentCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getCommentByProductId(productId);

        });

        CompletableFuture<Stock> stockCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getStockByProductId(productId);

        });

        CompletableFuture<Recommend> recommendCompletableFuture = CompletableFuture.supplyAsync(() -> {
            return productService.getRecommendProduct(productId);
        });

        Product product = productCompletableFuture.join();
        Comment commentByProductId = commentCompletableFuture.join();
        Stock stockByProductId = stockCompletableFuture.join();
        Recommend recommendProduct = recommendCompletableFuture.join();


        ProductInfoAggregate productInfoAggregate = new ProductInfoAggregate();
        productInfoAggregate.setProductId(productId);
        productInfoAggregate.setProduct(product);
        productInfoAggregate.setComment(commentByProductId);
        productInfoAggregate.setStock(stockByProductId);
        productInfoAggregate.setRecommend(recommendProduct);

        long end = System.currentTimeMillis();

        log.info("耗时：{}ms", end - start);


        log.info("测试获取商品信息：{}", productInfoAggregate);
    }
}

