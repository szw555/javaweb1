package com.example.springboot.Common;

import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.springboot.entity.User;
import com.example.springboot.exception.ServiceException;
import com.example.springboot.mapper.UserMapper;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class JwtInterceptor implements HandlerInterceptor
{

    @Resource
    private UserMapper userMapper;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (request.getRequestURI().contains("/login")) {
            return true;
        }
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();

        // 检查方法上是否有 @AuthAccess 注解
        if (method.isAnnotationPresent(AuthAccess.class)) {
            // 如果有注解，跳过token验证
            return true;
        }

        // 检查类上是否有 @AuthAccess 注解
        if (method.getDeclaringClass().isAnnotationPresent(AuthAccess.class)) {
            return true;
        }
        //放行OPTIONS请求
        String method1 = request.getMethod();
        if ("OPTIONS".equals(method1)) {
            return true;
        }

        String token = request.getHeader("token");
        if (StrUtil.isBlank(token)){
            token = request.getParameter("token");
        }
//        if(handler instanceof HandlerMethod){
//            Annotation[] annotations = ((HandlerMethod)handler).getMethod().getAnnotations();
//            if(annotations.length > 0){
//                return true;
//            }}
            if (StrUtil.isBlank(token)){
                throw new ServiceException("401","请登录");
            }
            String userId;
            try
            {
                userId= JWT.decode(token).getAudience().get(0);
            }
            catch (JWTDecodeException e)
            {
                throw new ServiceException("401","请登录");
            }
            User user=userMapper.selectid(Integer.valueOf(userId));
            if(user==null){
                throw new ServiceException("401","请登录");
            }
            JWTVerifier jwtVerifier=JWT.require(Algorithm.HMAC256(user.getPassword())).build();
            try
            {
                jwtVerifier.verify(token);
            }
            catch (JWTVerificationException e)
            {
                throw new ServiceException("401","请登录");
            }

                return true;


    }

}
