package com.qiyoule.common.web.apicode;


/**
 * 服务器接口编码常量
 *
 * @author huwei
 * @date 2022/7/5 17:02
 */
public class ApiCodeServer {
    /**
     * 系统执行出错
     */
    public ApiCode B0001() {
        return ApiCodeHelper.i18n("B0001", "系统执行出错");
    }

    /**
     * 系统执行超时
     */
    public ApiCode B0100() {
        return ApiCodeHelper.i18n("B0100", "系统执行超时");
    }

    /**
     * 系统订单处理超时
     */
    public ApiCode B0101() {
        return ApiCodeHelper.i18n("B0101", "系统订单处理超时");
    }

    /**
     * 系统容灾功能被触发
     */
    public ApiCode B0200() {
        return ApiCodeHelper.i18n("B0200", "系统容灾功能被触发");
    }

    /**
     * 系统限流
     */
    public ApiCode B0210() {
        return ApiCodeHelper.i18n("B0210", "系统限流");
    }

    /**
     * 系统功能降级
     */
    public ApiCode B0220(){
		return ApiCodeHelper.i18n("B0220", "系统功能降级");
	}
    /**
     * 系统资源异常
     */
    public ApiCode B0300(){
		return ApiCodeHelper.i18n("B0300", "系统资源异常");
	}
    /**
     * 系统资源耗尽
     */
    public ApiCode B0310(){
		return ApiCodeHelper.i18n("B0310", "系统资源耗尽");
	}
    /**
     * 系统磁盘空间耗尽
     */
    public ApiCode B0311(){
		return ApiCodeHelper.i18n("B0311", "系统磁盘空间耗尽");
	}
    /**
     * 系统内存耗尽
     */
    public ApiCode B0312(){
		return ApiCodeHelper.i18n("B0312", "系统内存耗尽");
	}
    /**
     * 文件句柄耗尽
     */
    public ApiCode B0313(){
		return ApiCodeHelper.i18n("B0313", "文件句柄耗尽");
	}
    /**
     * 系统连接池耗尽
     */
    public ApiCode B0314(){
		return ApiCodeHelper.i18n("B0314", "系统连接池耗尽");
	}
    /**
     * 系统线程池耗尽
     */
    public ApiCode B0315(){
		return ApiCodeHelper.i18n("B0315", "系统线程池耗尽");
	}
    /**
     * 系统资源访问异常
     */
    public ApiCode B0320(){
		return ApiCodeHelper.i18n("B0320", "系统资源访问异常");
	}
    /**
     * 系统读取磁盘文件失败
     */
    public ApiCode B0321(){
		return ApiCodeHelper.i18n("B0321", "系统读取磁盘文件失败");
	}
}
