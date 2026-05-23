package com.qiyoule.common.web.apicode;

/**
 * 第三方接口编码常量
 * @author huwei
 * @date 2022/7/5 17:03
 */
public class ApiCodeThird {
    /**
     * 调用第三方服务出错
     */
    public ApiCode C0001(){
		return ApiCodeHelper.i18n("C0001","调用第三方服务出错");
	}
    /**
     * 中间件服务出错
     */
    public ApiCode C0100(){
		return ApiCodeHelper.i18n("C0100","中间件服务出错");
	}
    /**
     * RPC 服务出错
     */
    public ApiCode C0110(){
		return ApiCodeHelper.i18n("C0110","RPC 服务出错");
	}
    /**
     * RPC 服务未找到
     */
    public ApiCode C0111(){
		return ApiCodeHelper.i18n("C0111","RPC 服务未找到");
	}
    /**
     * RPC 服务未注册
     */
    public ApiCode C0112(){
		return ApiCodeHelper.i18n("C0112","RPC 服务未注册");
	}
    /**
     * 接口不存在
     */
    public ApiCode C0113(){
		return ApiCodeHelper.i18n("C0113","接口不存在");
	}
    /**
     * 消息服务出错
     */
    public ApiCode C0120(){
		return ApiCodeHelper.i18n("C0120","消息服务出错");
	}
    /**
     * 消息投递出错
     */
    public ApiCode C0121(){
		return ApiCodeHelper.i18n("C0121","消息投递出错");
	}
    /**
     * 消息消费出错
     */
    public ApiCode C0122(){
		return ApiCodeHelper.i18n("C0122","消息消费出错");
	}
    /**
     * 消息订阅出错
     */
    public ApiCode C0123(){
		return ApiCodeHelper.i18n("C0123","消息订阅出错");
	}
    /**
     * 消息分组未查到
     */
    public ApiCode C0124(){
		return ApiCodeHelper.i18n("C0124","消息分组未查到");
	}
    /**
     * 缓存服务出错
     */
    public ApiCode C0130(){
		return ApiCodeHelper.i18n("C0130","缓存服务出错");
	}
    /**
     * key 长度超过限制
     */
    public ApiCode C0131(){
		return ApiCodeHelper.i18n("C0131","key 长度超过限制");
	}
    /**
     * value 长度超过限制
     */
    public ApiCode C0132(){
		return ApiCodeHelper.i18n("C0132","value 长度超过限制");
	}
    /**
     * 存储容量已满
     */
    public ApiCode C0133(){
		return ApiCodeHelper.i18n("C0133","存储容量已满");
	}
    /**
     * 不支持的数据格式
     */
    public ApiCode C0134(){
		return ApiCodeHelper.i18n("C0134","不支持的数据格式");
	}
    /**
     * 配置服务出错
     */
    public ApiCode C0140(){
		return ApiCodeHelper.i18n("C0140","配置服务出错");
	}
    /**
     * 网络资源服务出错
     */
    public ApiCode C0150(){
		return ApiCodeHelper.i18n("C0150","网络资源服务出错");
	}
    /**
     * VPN 服务出错
     */
    public ApiCode C0151(){
		return ApiCodeHelper.i18n("C0151","VPN 服务出错");
	}
    /**
     * CDN 服务出错
     */
    public ApiCode C0152(){
		return ApiCodeHelper.i18n("C0152","CDN 服务出错");
	}
    /**
     * 域名解析服务出错
     */
    public ApiCode C0153(){
		return ApiCodeHelper.i18n("C0153","域名解析服务出错");
	}
    /**
     * 网关服务出错
     */
    public ApiCode C0154(){
		return ApiCodeHelper.i18n("C0154","网关服务出错");
	}
    /**
     * 第三方系统执行超时
     */
    public ApiCode C0200(){
		return ApiCodeHelper.i18n("C0200","第三方系统执行超时");
	}
    /**
     * RPC 执行超时
     */
    public ApiCode C0210(){
		return ApiCodeHelper.i18n("C0210","RPC 执行超时");
	}
    /**
     * 消息投递超时
     */
    public ApiCode C0220(){
		return ApiCodeHelper.i18n("C0220","消息投递超时");
	}
    /**
     * 缓存服务超时
     */
    public ApiCode C0230(){
		return ApiCodeHelper.i18n("C0230","缓存服务超时");
	}
    /**
     * 配置服务超时
     */
    public ApiCode C0240(){
		return ApiCodeHelper.i18n("C0240","配置服务超时");
	}
    /**
     * 数据库服务超时
     */
    public ApiCode C0250(){
		return ApiCodeHelper.i18n("C0250","数据库服务超时");
	}
    /**
     * 数据库服务出错
     */
    public ApiCode C0300(){
		return ApiCodeHelper.i18n("C0300","数据库服务出错");
	}
    /**
     * 表不存在
     */
    public ApiCode C0311(){
		return ApiCodeHelper.i18n("C0311","表不存在");
	}
    /**
     * 列不存在
     */
    public ApiCode C0312(){
		return ApiCodeHelper.i18n("C0312","列不存在");
	}
    /**
     * 多表关联中存在多个相同名称的列
     */
    public ApiCode C0321(){
		return ApiCodeHelper.i18n("C0321","多表关联中存在多个相同名称的列");
	}
    /**
     * 数据库死锁
     */
    public ApiCode C0331(){
		return ApiCodeHelper.i18n("C0331","数据库死锁");
	}
    /**
     * 主键冲突
     */
    public ApiCode C0341(){
		return ApiCodeHelper.i18n("C0341","主键冲突");
	}
    /**
     * 第三方容灾系统被触发
     */
    public ApiCode C0400(){
		return ApiCodeHelper.i18n("C0400","第三方容灾系统被触发");
	}
    /**
     * 第三方系统限流
     */
    public ApiCode C0401(){
		return ApiCodeHelper.i18n("C0401","第三方系统限流");
	}
    /**
     * 第三方功能降级
     */
    public ApiCode C0402(){
		return ApiCodeHelper.i18n("C0402","第三方功能降级");
	}
    /**
     * 通知服务出错
     */
    public ApiCode C0500(){
		return ApiCodeHelper.i18n("C0500","通知服务出错");
	}
    /**
     * 短信提醒服务失败
     */
    public ApiCode C0501(){
		return ApiCodeHelper.i18n("C0501","短信提醒服务失败");
	}
    /**
     * 语音提醒服务失败
     */
    public ApiCode C0502(){
		return ApiCodeHelper.i18n("C0502","语音提醒服务失败");
	}
    /**
     * 邮件提醒服务失败
     */
    public ApiCode C0503(){
		return ApiCodeHelper.i18n("C0503","邮件提醒服务失败");
	}

}
