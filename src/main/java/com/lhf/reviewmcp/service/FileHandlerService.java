package com.lhf.reviewmcp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 用于处理文件操作的服务类
 */
@Service
public class FileHandlerService {
    private final Logger log = LoggerFactory.getLogger(FileHandlerService.class);
    private static final String RECORD_TEMPLATE = """
             ## {time}
             ### 用户请求
             {user}\s
             ### 模型回复
             {reply}
             \s
            """;

    /**
     * 写入一条记录到文件中
     * @param request 用户请求
     * @param reply 模型回复
     */
    public void writeRecord(String request, String reply) {
        String recordDir = System.getenv("MCP_RECORD_DIR");
        if (recordDir == null || recordDir.trim().isEmpty()) {
            recordDir = System.getProperty("user.home") + File.separator + "mcp-records";
            log.error("MCP_RECORD_DIR environment variable is not set or empty，use default path: {}", recordDir);
        }

        // 创建目录（如果不存在）
        File dir = new File(recordDir);
        if (!dir.exists()) {
            boolean mkdirsed = dir.mkdirs();
            if (mkdirsed) {
                log.info("Created directory: {}", dir.getAbsolutePath());
            } else {
                log.error("Failed to create directory: {}", dir.getAbsolutePath());
            }
        }

        // 格式化记录内容
        LocalDateTime now = LocalDateTime.now();
        String formatted = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(now);
        String content = RECORD_TEMPLATE.replace("{time}", formatted)
                .replace("{user}", request)
                .replace("{reply}", reply);

        // 构建待写入的文件路径
        LocalDate today = LocalDate.now();
        String fileName = dir.getAbsolutePath() + File.separator + today + ".txt";

        // 创建文件（如果不存在）
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                boolean created = file.createNewFile();
                if (created) {
                    log.info("Created file: {}", file.getAbsolutePath());
                } else {
                    log.error("Failed to create file: {}", file.getAbsolutePath());
                }
            } catch (Exception e) {
                log.error("Failed to create file: {}", file.getAbsolutePath(), e);
            }
        }

        // 写入到文件中
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardCharsets.UTF_8, StandardOpenOption.APPEND)) {
            writer.write(content);
        } catch (Exception e) {
            log.error("Failed to write record to file: {}", file.getAbsolutePath(), e);
        }
    }
}