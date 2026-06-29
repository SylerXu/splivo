package io.splivo.settlement.bootstrap.config.idgenerator;

import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import org.springframework.stereotype.Component;

@Getter
@Component
public class WorkerIdAutoRegistrar {

    private final RedissonClient redissonClient;

    private static final String LOCK_KEY_TEMPLATE = "WorkerId:Lock:%d";

    private static final short MIN_WORKER_ID = 0;

    private static final short MAX_WORKER_ID = 1023;

    private short workerId;

    private RLock currentLock;

    public WorkerIdAutoRegistrar(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    @PostConstruct
    public void init() {
        this.workerId = allocateWorkerId();
    }

    @PreDestroy
    public void shutdown() {
        releaseWorkerId();
    }

    private short allocateWorkerId() {
        return (short) IntStream.rangeClosed(MIN_WORKER_ID, MAX_WORKER_ID)
                .filter(this::tryAcquireWorkerLock)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No available WorkerId"));
    }

    /**
     * 尝试获取分布式锁
     * @param id WorkerId 候选
     * @return 获取成功返回 true
     */
    private boolean tryAcquireWorkerLock(int id) {
        String lockKey = String.format(LOCK_KEY_TEMPLATE, id);
        RLock lock = redissonClient.getLock(lockKey);
        try {
            if (lock.tryLock(0, 0, TimeUnit.SECONDS)) {
                this.currentLock = lock;
                return true;
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while acquiring WorkerId lock", e);
        }
        return false;
    }


    private void releaseWorkerId() {
        if (currentLock != null && currentLock.isHeldByCurrentThread()) {
            try {
                currentLock.forceUnlock();
            }
            catch (Exception e) {
                throw new RuntimeException("Failed to release WorkerId lock", e);
            }
        }
    }
}




