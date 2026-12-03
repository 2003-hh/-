package com.teachdemo.ecommerce.repository;

import java.util.Map;
import org.apache.ibatis.builder.xml.XMLMapperBuilder;
import org.apache.ibatis.session.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import static org.assertj.core.api.Assertions.assertThat;

class MapperContractTest {

    private static final Configuration CONFIGURATION = new Configuration();

    @BeforeAll
    static void loadMappers() throws Exception {
        var resolver = new PathMatchingResourcePatternResolver();
        for (var mapper : resolver.getResources("classpath:/mapper/*.xml")) {
            try (var input = mapper.getInputStream()) {
                new XMLMapperBuilder(input, CONFIGURATION, mapper.getDescription(),
                    CONFIGURATION.getSqlFragments()).parse();
            }
        }
    }

    @Test
    void agentCanQueryAfterSalesByOrderNumber() {
        var sql = sql(AfterSaleRequestRepository.class, "findByOrderNo",
            Map.of("orderNo", "example"));
        assertThat(sql).contains("order_no` = ?");
    }

    @Test
    void agentCanQueryOrderByNumber() {
        var sql = sql(OrderRepository.class, "findByOrderNo",
            Map.of("orderNo", "example"));
        assertThat(sql).contains("order_no` = ?");
    }

    private String sql(Class<?> mapper, String statement, Map<String, Object> parameters) {
        return CONFIGURATION.getMappedStatement(mapper.getName() + "." + statement)
            .getBoundSql(parameters).getSql().replaceAll("\\s+", " ").strip();
    }
}
