package com.education.music.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable()
            .authorizeRequests()
            .antMatchers("/api/auth/**").permitAll() // 允许所有用户访问登录接口
            .antMatchers("/api/teachers/exams").permitAll() // 允许访问考试列表接口
            .antMatchers("/api/teachers/scores/exam/**").permitAll() // 允许访问成绩查询接口
            .anyRequest().authenticated() // 其他所有请求都需要认证
            .and()
            .httpBasic().disable() // 禁用HTTP Basic认证
            .formLogin().disable(); // 禁用表单登录
    }
}