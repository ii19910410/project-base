package com.qiyoule.common.web.apicode;

/**
 * 用户接口编码常量
 *
 * @author huwei
 * @date 2022/7/5 17:01
 */
public class ApiCodeUser {
    /**
     * 前缀
     */
    public static final String PREFIX = "A";

    /**
     * 用户端错误
     */
    public ApiCode A0001() {
        return ApiCodeHelper.i18n("A0001", "用户端错误");
    }

    /**
     * 用户端错误
     */
    public ApiCode A0002(){
        return ApiCodeHelper.i18n("A0002","用户端参数错误");
    }

    /**
     * 用户未登陆
     */
    public ApiCode A0003() {
        return ApiCodeHelper.i18n("A0003", "用户未登陆");
    }

    /**
     * 用户未登陆
     */
    public ApiCode A0004() {
        return ApiCodeHelper.i18n("A0004", "操作资源不存在");
    }

    /**
     * 无权访问/操作
     */
    public ApiCode A0005() {
        return ApiCodeHelper.i18n("A0005", "无权访问/操作");
    }

    /**
     * 频繁请求：请求正在处理中
     */
    public ApiCode A0006() {
        return ApiCodeHelper.i18n("A0006", "频繁请求：请求正在处理中");
    }

    /**
     * 数据已存在
     */
    public ApiCode A0007() {
        return ApiCodeHelper.i18n("A0007", "数据已存在");
    }

    /**
     * 用户注册错误
     */
    public ApiCode A0100() {
        return ApiCodeHelper.i18n("A0100", "用户注册错误");
    }

    /**
     * 用户未同意隐私协议
     */
    public ApiCode A0101() {
        return ApiCodeHelper.i18n("A0101", "用户未同意隐私协议");
    }

    /**
     * 注册国家或地区受限
     */
    public ApiCode A0102() {
        return ApiCodeHelper.i18n("A0102", "注册国家或地区受限");
    }

    /**
     * 用户名校验失败
     */
    public ApiCode A0110() {
        return ApiCodeHelper.i18n("A0110", "用户名校验失败");
    }

    /**
     * 用户名已存在
     */
    public ApiCode A0111() {
        return ApiCodeHelper.i18n("A0111", "用户名已存在");
    }

    /**
     * 用户名包含敏感词
     */
    public ApiCode A0112() {
        return ApiCodeHelper.i18n("A0112", "用户名包含敏感词");
    }

    /**
     * 用户名包含特殊字符
     */
    public ApiCode A0113() {
        return ApiCodeHelper.i18n("A0113", "用户名包含特殊字符");
    }

    /**
     * 密码校验失败
     */
    public ApiCode A0120() {
        return ApiCodeHelper.i18n("A0120", "密码校验失败");
    }

    /**
     * 密码长度不够
     */
    public ApiCode A0121() {
        return ApiCodeHelper.i18n("A0121", "密码长度不够");
    }

    /**
     * 密码强度不够
     */
    public ApiCode A0122() {
        return ApiCodeHelper.i18n("A0122", "密码强度不够");
    }

    /**
     * 校验码输入错误
     */
    public ApiCode A0130() {
        return ApiCodeHelper.i18n("A0130", "校验码输入错误");
    }

    /**
     * 短信校验码输入错误
     */
    public ApiCode A0131() {
        return ApiCodeHelper.i18n("A0131", "短信校验码输入错误");
    }

    /**
     * 邮件校验码输入错误
     */
    public ApiCode A0132() {
        return ApiCodeHelper.i18n("A0132", "邮件校验码输入错误");
    }

    /**
     * 语音校验码输入错误
     */
    public ApiCode A0133() {
        return ApiCodeHelper.i18n("A0133", "语音校验码输入错误");
    }

    /**
     * 用户证件异常
     */
    public ApiCode A0140() {
        return ApiCodeHelper.i18n("A0140", "用户证件异常");
    }

    /**
     * 用户证件类型未选择
     */
    public ApiCode A0141() {
        return ApiCodeHelper.i18n("A0141", "用户证件类型未选择");
    }

    /**
     * 大陆身份证编号校验非法
     */
    public ApiCode A0142() {
        return ApiCodeHelper.i18n("A0142", "大陆身份证编号校验非法");
    }

    /**
     * 护照编号校验非法
     */
    public ApiCode A0143() {
        return ApiCodeHelper.i18n("A0143", "护照编号校验非法");
    }

    /**
     * 军官证编号校验非法
     */
    public ApiCode A0144() {
        return ApiCodeHelper.i18n("A0144", "军官证编号校验非法");
    }

    /**
     * 用户基本信息校验失败
     */
    public ApiCode A0150() {
        return ApiCodeHelper.i18n("A0150", "用户基本信息校验失败");
    }

    /**
     * 手机格式校验失败
     */
    public ApiCode A0151() {
        return ApiCodeHelper.i18n("A0151", "手机格式校验失败");
    }

    /**
     * 地址格式校验失败
     */
    public ApiCode A0152() {
        return ApiCodeHelper.i18n("A0152", "地址格式校验失败");
    }

    /**
     * 邮箱格式校验失败
     */
    public ApiCode A0153() {
        return ApiCodeHelper.i18n("A0153", "邮箱格式校验失败");
    }

    /**
     * 用户登陆异常
     */
    public ApiCode A0200() {
        return ApiCodeHelper.i18n("A0200", "用户登陆异常");
    }

    /**
     * 用户账户不存在
     */
    public ApiCode A0201() {
        return ApiCodeHelper.i18n("A0201", "用户账户不存在");
    }

    /**
     * 用户账户被冻结
     */
    public ApiCode A0202() {
        return ApiCodeHelper.i18n("A0202", "用户账户被冻结");
    }

    /**
     * 用户账户已作废
     */
    public ApiCode A0203() {
        return ApiCodeHelper.i18n("A0203", "用户账户已作废");
    }

    /**
     * 用户密码错误
     */
    public ApiCode A0210() {
        return ApiCodeHelper.i18n("A0210", "用户密码错误");
    }

    /**
     * 用户输入密码次数超限
     */
    public ApiCode A0211() {
        return ApiCodeHelper.i18n("A0211", "用户输入密码次数超限");
    }

    /**
     * 用户身份校验失败
     */
    public ApiCode A0220() {
        return ApiCodeHelper.i18n("A0220", "用户身份校验失败");
    }

    /**
     * 用户指纹识别失败
     */
    public ApiCode A0221() {
        return ApiCodeHelper.i18n("A0221", "用户指纹识别失败");
    }

    /**
     * 用户面容识别失败
     */
    public ApiCode A0222() {
        return ApiCodeHelper.i18n("A0222", "用户面容识别失败");
    }

    /**
     * 用户未获得第三方登陆授权
     */
    public ApiCode A0223() {
        return ApiCodeHelper.i18n("A0223", "用户未获得第三方登陆授权");
    }

    /**
     * 用户登陆已过期
     */
    public ApiCode A0230() {
        return ApiCodeHelper.i18n("A0230", "用户登陆已过期");
    }

    /**
     * 用户验证码错误
     */
    public ApiCode A0240() {
        return ApiCodeHelper.i18n("A0240", "用户验证码错误");
    }

    /**
     * 用户验证码尝试次数超限
     */
    public ApiCode A0241() {
        return ApiCodeHelper.i18n("A0241", "用户验证码尝试次数超限");
    }

    /**
     * 访问权限异常
     */
    public ApiCode A0300() {
        return ApiCodeHelper.i18n("A0300", "访问权限异常");
    }

    /**
     * 访问未授权
     */
    public ApiCode A0301() {
        return ApiCodeHelper.i18n("A0301", "访问未授权");
    }

    /**
     * 正在授权中
     */
    public ApiCode A0302() {
        return ApiCodeHelper.i18n("A0302", "正在授权中");
    }

    /**
     * 用户授权申请被拒绝
     */
    public ApiCode A0303() {
        return ApiCodeHelper.i18n("A0303", "用户授权申请被拒绝");
    }

    /**
     * 因访问对象隐私设置被拦截
     */
    public ApiCode A0310() {
        return ApiCodeHelper.i18n("A0310", "因访问对象隐私设置被拦截");
    }

    /**
     * 授权已过期
     */
    public ApiCode A0311() {
        return ApiCodeHelper.i18n("A0311", "授权已过期");
    }

    /**
     * 无权限使用 API
     */
    public ApiCode A0312() {
        return ApiCodeHelper.i18n("A0312", "无权限使用 API");
    }

    /**
     * 用户访问被拦截
     */
    public ApiCode A0320() {
        return ApiCodeHelper.i18n("A0320", "用户访问被拦截");
    }

    /**
     * 黑名单用户
     */
    public ApiCode A0321() {
        return ApiCodeHelper.i18n("A0321", "黑名单用户");
    }

    /**
     * 账号被冻结
     */
    public ApiCode A0322() {
        return ApiCodeHelper.i18n("A0322", "账号被冻结");
    }

    /**
     * 非法 IP 地址
     */
    public ApiCode A0323() {
        return ApiCodeHelper.i18n("A0323", "非法 IP 地址");
    }

    /**
     * 网关访问受限
     */
    public ApiCode A0324() {
        return ApiCodeHelper.i18n("A0324", "网关访问受限");
    }

    /**
     * 地域黑名单
     */
    public ApiCode A0325() {
        return ApiCodeHelper.i18n("A0325", "地域黑名单");
    }

    /**
     * 服务已欠费
     */
    public ApiCode A0330() {
        return ApiCodeHelper.i18n("A0330", "服务已欠费");
    }

    /**
     * 用户签名异常
     */
    public ApiCode A0340() {
        return ApiCodeHelper.i18n("A0340", "用户签名异常");
    }

    /**
     * RSA 签名错误
     */
    public ApiCode A0341() {
        return ApiCodeHelper.i18n("A0341", "RSA 签名错误");
    }

    /**
     * 用户请求参数错误
     */
    public ApiCode A0400() {
        return ApiCodeHelper.i18n("A0400", "用户请求参数错误");
    }

    /**
     * 包含非法恶意跳转链接
     */
    public ApiCode A0401() {
        return ApiCodeHelper.i18n("A0401", "包含非法恶意跳转链接");
    }

    /**
     * 无效的用户输入
     */
    public ApiCode A0402() {
        return ApiCodeHelper.i18n("A0402", "无效的用户输入");
    }

    /**
     * 请求必填参数为空
     */
    public ApiCode A0410() {
        return ApiCodeHelper.i18n("A0410", "请求必填参数为空");
    }

    /**
     * 用户订单号为空
     */
    public ApiCode A0411() {
        return ApiCodeHelper.i18n("A0411", "用户订单号为空");
    }

    /**
     * 订购数量为空
     */
    public ApiCode A0412() {
        return ApiCodeHelper.i18n("A0412", "订购数量为空");
    }

    /**
     * 缺少时间戳参数
     */
    public ApiCode A0413() {
        return ApiCodeHelper.i18n("A0413", "缺少时间戳参数");
    }

    /**
     * 非法的时间戳参数
     */
    public ApiCode A0414() {
        return ApiCodeHelper.i18n("A0414", "非法的时间戳参数");
    }

    /**
     * 请求参数值超出允许的范围
     */
    public ApiCode A0420() {
        return ApiCodeHelper.i18n("A0420", "请求参数值超出允许的范围");
    }

    /**
     * 参数格式不匹配
     */
    public ApiCode A0421() {
        return ApiCodeHelper.i18n("A0421", "参数格式不匹配");
    }

    /**
     * 地址不在服务范围
     */
    public ApiCode A0422() {
        return ApiCodeHelper.i18n("A0422", "地址不在服务范围");
    }

    /**
     * 时间不在服务范围
     */
    public ApiCode A0423() {
        return ApiCodeHelper.i18n("A0423", "时间不在服务范围");
    }

    /**
     * 金额超出限制
     */
    public ApiCode A0424() {
        return ApiCodeHelper.i18n("A0424", "金额超出限制");
    }

    /**
     * 数量超出限制
     */
    public ApiCode A0425() {
        return ApiCodeHelper.i18n("A0425", "数量超出限制");
    }

    /**
     * 请求批量处理总个数超出限制
     */
    public ApiCode A0426() {
        return ApiCodeHelper.i18n("A0426", "请求批量处理总个数超出限制");
    }

    /**
     * 请求 JSON 解析失败
     */
    public ApiCode A0427() {
        return ApiCodeHelper.i18n("A0427", "请求 JSON 解析失败");
    }

    /**
     * 用户输入内容非法
     */
    public ApiCode A0430() {
        return ApiCodeHelper.i18n("A0430", "用户输入内容非法");
    }

    /**
     * 包含违禁敏感词
     */
    public ApiCode A0431() {
        return ApiCodeHelper.i18n("A0431", "包含违禁敏感词");
    }

    /**
     * 图片包含违禁信息
     */
    public ApiCode A0432() {
        return ApiCodeHelper.i18n("A0432", "图片包含违禁信息");
    }

    /**
     * 文件侵犯版权
     */
    public ApiCode A0433() {
        return ApiCodeHelper.i18n("A0433", "文件侵犯版权");
    }

    /**
     * 用户操作异常
     */
    public ApiCode A0440() {
        return ApiCodeHelper.i18n("A0440", "用户操作异常");
    }

    /**
     * 用户支付超时
     */
    public ApiCode A0441() {
        return ApiCodeHelper.i18n("A0441", "用户支付超时");
    }

    /**
     * 确认订单超时
     */
    public ApiCode A0442() {
        return ApiCodeHelper.i18n("A0442", "确认订单超时");
    }

    /**
     * 订单已关闭
     */
    public ApiCode A0443() {
        return ApiCodeHelper.i18n("A0443", "订单已关闭");
    }

    /**
     * 用户请求服务异常
     */
    public ApiCode A0500() {
        return ApiCodeHelper.i18n("A0500", "用户请求服务异常");
    }

    /**
     * 请求次数超出限制
     */
    public ApiCode A0501() {
        return ApiCodeHelper.i18n("A0501", "请求次数超出限制");
    }

    /**
     * 请求并发数超出限制
     */
    public ApiCode A0502() {
        return ApiCodeHelper.i18n("A0502", "请求并发数超出限制");
    }

    /**
     * 用户操作请等待
     */
    public ApiCode A0503() {
        return ApiCodeHelper.i18n("A0503", "用户操作请等待");
    }

    /**
     * WebSocket 连接异常
     */
    public ApiCode A0504() {
        return ApiCodeHelper.i18n("A0504", "WebSocket 连接异常");
    }

    /**
     * WebSocket 连接断开
     */
    public ApiCode A0505() {
        return ApiCodeHelper.i18n("A0505", "WebSocket 连接断开");
    }

    /**
     * 用户重复请求
     */
    public ApiCode A0506() {
        return ApiCodeHelper.i18n("A0506", "用户重复请求");
    }

    /**
     * 用户资源异常
     */
    public ApiCode A0600() {
        return ApiCodeHelper.i18n("A0600", "用户资源异常");
    }

    /**
     * 账户余额不足
     */
    public ApiCode A0601() {
        return ApiCodeHelper.i18n("A0601", "账户余额不足");
    }

    /**
     * 用户磁盘空间不足
     */
    public ApiCode A0602() {
        return ApiCodeHelper.i18n("A0602", "用户磁盘空间不足");
    }

    /**
     * 用户内存空间不足
     */
    public ApiCode A0603() {
        return ApiCodeHelper.i18n("A0603", "用户内存空间不足");
    }

    /**
     * 用户 OSS 容量不足
     */
    public ApiCode A0604() {
        return ApiCodeHelper.i18n("A0604", "用户 OSS 容量不足");
    }

    /**
     * 用户配额已用光 蚂蚁森林浇水数或每天抽奖数
     */
    public ApiCode A0605() {
        return ApiCodeHelper.i18n("A0605", "用户配额已用光 蚂蚁森林浇水数或每天抽奖数");
    }

    /**
     * 用户上传文件异常
     */
    public ApiCode A0700() {
        return ApiCodeHelper.i18n("A0700", "用户上传文件异常");
    }

    /**
     * 用户上传文件类型不匹配
     */
    public ApiCode A0701() {
        return ApiCodeHelper.i18n("A0701", "用户上传文件类型不匹配");
    }

    /**
     * 用户上传文件太大
     */
    public ApiCode A0702() {
        return ApiCodeHelper.i18n("A0702", "用户上传文件太大");
    }

    /**
     * 用户上传图片太大
     */
    public ApiCode A0703() {
        return ApiCodeHelper.i18n("A0703", "用户上传图片太大");
    }

    /**
     * 用户上传视频太大
     */
    public ApiCode A0704() {
        return ApiCodeHelper.i18n("A0704", "用户上传视频太大");
    }

    /**
     * 用户上传压缩文件太大
     */
    public ApiCode A0705() {
        return ApiCodeHelper.i18n("A0705", "用户上传压缩文件太大");
    }

    /**
     * 用户当前版本异常
     */
    public ApiCode A0800() {
        return ApiCodeHelper.i18n("A0800", "用户当前版本异常");
    }

    /**
     * 用户安装版本与系统不匹配
     */
    public ApiCode A0801() {
        return ApiCodeHelper.i18n("A0801", "用户安装版本与系统不匹配");
    }

    /**
     * 用户安装版本过低
     */
    public ApiCode A0802() {
        return ApiCodeHelper.i18n("A0802", "用户安装版本过低");
    }

    /**
     * 用户安装版本过高
     */
    public ApiCode A0803() {
        return ApiCodeHelper.i18n("A0803", "用户安装版本过高");
    }

    /**
     * 用户安装版本已过期
     */
    public ApiCode A0804() {
        return ApiCodeHelper.i18n("A0804", "用户安装版本已过期");
    }

    /**
     * 用户 API 请求版本不匹配
     */
    public ApiCode A0805() {
        return ApiCodeHelper.i18n("A0805", "用户 API 请求版本不匹配");
    }

    /**
     * 用户 API 请求版本过高
     */
    public ApiCode A0806() {
        return ApiCodeHelper.i18n("A0806", "用户 API 请求版本过高");
    }

    /**
     * 用户 API 请求版本过低
     */
    public ApiCode A0807() {
        return ApiCodeHelper.i18n("A0807", "用户 API 请求版本过低");
    }

    /**
     * 用户隐私未授权
     */
    public ApiCode A0900() {
        return ApiCodeHelper.i18n("A0900", "用户隐私未授权");
    }

    /**
     * 用户隐私未签署
     */
    public ApiCode A0901() {
        return ApiCodeHelper.i18n("A0901", "用户隐私未签署");
    }

    /**
     * 用户摄像头未授权
     */
    public ApiCode A0902() {
        return ApiCodeHelper.i18n("A0902", "用户摄像头未授权");
    }

    /**
     * 用户相机未授权
     */
    public ApiCode A0903() {
        return ApiCodeHelper.i18n("A0903", "用户相机未授权");
    }

    /**
     * 用户图片库未授权
     */
    public ApiCode A0904() {
        return ApiCodeHelper.i18n("A0904", "用户图片库未授权");
    }

    /**
     * 用户文件未授权
     */
    public ApiCode A0905() {
        return ApiCodeHelper.i18n("A0905", "用户文件未授权");
    }

    /**
     * 用户位置信息未授权
     */
    public ApiCode A0906() {
        return ApiCodeHelper.i18n("A0906", "用户位置信息未授权");
    }

    /**
     * 用户通讯录未授权
     */
    public ApiCode A0907() {
        return ApiCodeHelper.i18n("A0907", "用户通讯录未授权");
    }

    /**
     * 用户设备异常
     */
    public ApiCode A1000() {
        return ApiCodeHelper.i18n("A1000", "用户设备异常");
    }

    /**
     * 用户相机异常
     */
    public ApiCode A1001() {
        return ApiCodeHelper.i18n("A1001", "用户相机异常");
    }

    /**
     * 用户麦克风异常
     */
    public ApiCode A1002() {
        return ApiCodeHelper.i18n("A1002", "用户麦克风异常");
    }

    /**
     * 用户听筒异常
     */
    public ApiCode A1003() {
        return ApiCodeHelper.i18n("A1003", "用户听筒异常");
    }

    /**
     * 用户扬声器异常
     */
    public ApiCode A1004() {
        return ApiCodeHelper.i18n("A1004", "用户扬声器异常");
    }

    /**
     * 用户 GPS 定位异常
     */
    public ApiCode A1005() {
        return ApiCodeHelper.i18n("A1005", "用户 GPS 定位异常");
    }
}
