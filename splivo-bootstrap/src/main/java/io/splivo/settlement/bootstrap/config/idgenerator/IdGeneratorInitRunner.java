package io.splivo.settlement.bootstrap.config.idgenerator;

import com.github.yitter.contract.IdGeneratorOptions;
import com.github.yitter.idgen.YitIdHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * ID生成器初始化运行器
 * <p>
 * 基于 Redis 分布式锁实现 workerId 自动分配，支持多实例部署。
 * </p>
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class IdGeneratorInitRunner implements CommandLineRunner {


    private final IdGeneratorProperties properties;

    private final WorkerIdAutoRegistrar workerIdAutoRegistrar;


    @Override
    public void run(String... args) {
        var workerId = workerIdAutoRegistrar.getWorkerId();
        var baseTime = properties.getBaseTime();

        // 配置 YitIdHelper
        var options = new IdGeneratorOptions(workerId);
        options.WorkerIdBitLength = properties.getWorkerIdBitLength();
        options.SeqBitLength = properties.getSeqBitLength();
        options.BaseTime = baseTime;
        YitIdHelper.setIdGenerator(options);
        log.info("IdGeneratorInitRunner 生成器初始化完成 -> workerId={} -> baseTime;{}", workerId, baseTime);
    }
}



