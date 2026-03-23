FROM eclipse-temurin:17-jre-jammy

LABEL org.opencontainers.image.title="ruoyi-wms" \
      org.opencontainers.image.description="RuoYi WMS backend"

ENV TZ=Asia/Shanghai \
    SERVER_PORT=8180 \
    LOG_PATH=/var/log/ruoyi \
    JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF-8 -XX:MaxRAMPercentage=75.0"

WORKDIR /app

RUN groupadd --system --gid 10001 ruoyi \
    && useradd --system --uid 10001 --gid ruoyi --home-dir /app --shell /usr/sbin/nologin ruoyi \
    && mkdir -p /app/temp /var/log/ruoyi \
    && chown -R ruoyi:ruoyi /app /var/log/ruoyi

COPY --chown=ruoyi:ruoyi target/ruoyi-admin-wms.jar /app/app.jar

USER ruoyi:ruoyi

EXPOSE 8180

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
