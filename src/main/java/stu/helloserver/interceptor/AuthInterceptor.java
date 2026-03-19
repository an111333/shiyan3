package stu.helloserver.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import stu.helloserver.common.Result;

import java.io.PrintWriter;

/**
 * 拦截器（附加题之前版本）：仅放行/login，其余/api/请求都校验Token
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 仅放行登录接口（POST /api/users/login）
        String requestURI = request.getRequestURI();
        if ("/api/users/login".equals(requestURI) && "POST".equals(request.getMethod())) {
            return true;
        }

        // 2. 所有/api/开头的其他请求，都校验Token
        String token = request.getHeader("Authorization");
        if (token == null || token.trim().isEmpty()) {
            // 返回401自定义JSON，HTTP状态码保持200（任务3.1要求）
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(200);

            Result<String> result = Result.fail(401, "登录凭证已缺失,请重新登录");
            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(result);

            PrintWriter writer = response.getWriter();
            writer.write(json);
            writer.flush();
            writer.close();

            return false; // 拦截请求
        }

        // 3. Token非空 → 放行（不校验有效性，任务3.2仅要求校验是否存在）
        return true;
    }
}