package com.kernel.server.discuss.utils;

import com.kernel.framework.utils.SpringContextHolder;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * Discuss 模块分布式锁工具类
 * 
 * 用于需要并发控制的关键操作，如会话状态更新、大纲生成等
 * 
 * @author kernel
 */
public class DiscussLockUtils {

    private static final Logger log = LoggerFactory.getLogger(DiscussLockUtils.class);

    /**
     * 默认锁等待时间（秒）
     */
    private static final long DEFAULT_WAIT_TIME = 10;

    /**
     * 默认锁持有时间（秒）
     */
    private static final long DEFAULT_LEASE_TIME = 30;

    /**
     * 获取 RedissonClient
     */
    private static RedissonClient getRedissonClient() {
        return SpringContextHolder.getBean(RedissonClient.class);
    }

    /**
     * 执行带会话锁的操作
     * 
     * @param sessionKey 会话标识
     * @param action 要执行的操作
     * @param <T> 返回类型
     * @return 操作结果
     */
    public static <T> T executeWithSessionLock(String sessionKey, Supplier<T> action) {
        String lockKey = DiscussCacheConstants.SESSION_UPDATE_LOCK + sessionKey;
        return executeWithLock(lockKey, action);
    }

    /**
     * 执行带大纲生成锁的操作
     * 
     * @param topicId 主题ID
     * @param action 要执行的操作
     * @param <T> 返回类型
     * @return 操作结果
     */
    public static <T> T executeWithOutlineLock(Long topicId, Supplier<T> action) {
        String lockKey = DiscussCacheConstants.OUTLINE_GENERATE_LOCK + topicId;
        return executeWithLock(lockKey, action);
    }

    /**
     * 执行带锁的操作
     * 
     * @param lockKey 锁的Key
     * @param action 要执行的操作
     * @param <T> 返回类型
     * @return 操作结果
     */
    public static <T> T executeWithLock(String lockKey, Supplier<T> action) {
        return executeWithLock(lockKey, DEFAULT_WAIT_TIME, DEFAULT_LEASE_TIME, action);
    }

    /**
     * 执行带锁的操作（自定义超时时间）
     * 
     * @param lockKey 锁的Key
     * @param waitTime 等待锁的最大时间（秒）
     * @param leaseTime 持有锁的最大时间（秒）
     * @param action 要执行的操作
     * @param <T> 返回类型
     * @return 操作结果
     */
    public static <T> T executeWithLock(String lockKey, long waitTime, long leaseTime, Supplier<T> action) {
        RedissonClient redissonClient = getRedissonClient();
        RLock lock = redissonClient.getLock(lockKey);

        boolean acquired = false;
        try {
            acquired = lock.tryLock(waitTime, leaseTime, TimeUnit.SECONDS);
            if (acquired) {
                log.debug("[DiscussLock] 获取锁成功: {}", lockKey);
                return action.get();
            } else {
                log.warn("[DiscussLock] 获取锁超时: {}", lockKey);
                throw new RuntimeException("获取分布式锁超时，请稍后重试");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("[DiscussLock] 获取锁被中断: {}", lockKey, e);
            throw new RuntimeException("获取分布式锁被中断", e);
        } finally {
            if (acquired && lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.debug("[DiscussLock] 释放锁成功: {}", lockKey);
            }
        }
    }

    /**
     * 尝试获取会话锁并执行操作（非阻塞）
     * 
     * @param sessionKey 会话标识
     * @param action 要执行的操作
     * @param fallback 获取锁失败时的备用操作
     * @param <T> 返回类型
     * @return 操作结果
     */
    public static <T> T tryExecuteWithSessionLock(String sessionKey, Supplier<T> action, Supplier<T> fallback) {
        String lockKey = DiscussCacheConstants.SESSION_UPDATE_LOCK + sessionKey;
        RedissonClient redissonClient = getRedissonClient();
        RLock lock = redissonClient.getLock(lockKey);

        boolean acquired = false;
        try {
            acquired = lock.tryLock();
            if (acquired) {
                log.debug("[DiscussLock] 尝试获取锁成功: {}", lockKey);
                return action.get();
            } else {
                log.debug("[DiscussLock] 尝试获取锁失败，执行备用逻辑: {}", lockKey);
                return fallback.get();
            }
        } finally {
            if (acquired && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}

