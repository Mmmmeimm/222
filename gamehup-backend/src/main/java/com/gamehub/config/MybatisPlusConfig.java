package com.gamehub.config;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.MybatisXMLLanguageDriver;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * Mybatis-Plus 配置类
 * 配置分页插件和 SQL 会话工厂
 */
@Configuration
@MapperScan("com.gamehub.mapper")
public class MybatisPlusConfig {

    /**
     * 配置 Mybatis-Plus 拦截器
     * 添加分页插件
     * 
     * @return Mybatis-Plus 拦截器
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 添加分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        return interceptor;
    }

    /**
     * 配置 SQL 会话工厂
     * 
     * @param dataSource 数据源
     * @return SQL 会话工厂
     * @throws Exception 配置异常
     */
    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        MybatisSqlSessionFactoryBean factory = new MybatisSqlSessionFactoryBean();
        factory.setDataSource(dataSource);
        MybatisConfiguration configuration = new MybatisConfiguration();
        // 设置默认语言驱动
        configuration.setDefaultScriptingLanguage(MybatisXMLLanguageDriver.class);
        // 开启下划线转驼峰命名
        configuration.setMapUnderscoreToCamelCase(true);
        factory.setConfiguration(configuration);
        // 设置插件
        factory.setPlugins(mybatisPlusInterceptor());
        return factory.getObject();
    }
}
