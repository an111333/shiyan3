package stu.helloserver.common;

/**
 * 统一响应状态码（仅保留核心状态码）
 */
public enum ResultCode {
    SUCCESS(200, "操作成功"),
    UNAUTHORIZED(401, "登录凭证已缺失,请重新登录");

    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}