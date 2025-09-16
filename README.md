# Spring Boot + ELK (Elasticsearch, Logstash, Kibana)

## Run
```bash
# Linux first-run
sudo sysctl -w vm.max_map_count=262144

# Start
docker compose up -d --build

# Generate logs
curl -i http://localhost:8080/hello
curl -H "X-Correlation-Id: demo-123" -i http://localhost:8080/hello

# Kibana
# http://localhost:5601  (elastic / changeme)
# Create data view: spring-logs-* (time field: @timestamp)
```
