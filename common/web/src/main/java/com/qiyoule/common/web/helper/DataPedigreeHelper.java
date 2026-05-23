package com.qiyoule.common.web.helper;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.domain.DataPedigree;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.qiyoule.common.web.result.Result;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据族谱帮助类
 * @author huwei
 * @date 2023/2/1 11:25
 */
public class DataPedigreeHelper {

    /**
     * 初始化级联信息
     * @param source
     * @param parentId
     * @param ParentGetter
     * @param lastChildGetter
     */
    public static void initCascadeField(DataPedigree source , String parentId , ParentGetter ParentGetter , LastChildGetter lastChildGetter){ ;
        if(StrUtil.isNotBlank(parentId)){
            DataPedigree parent = ParentGetter.get(parentId);
            AssertUtil.isNotNull(parent , ServiceRuntimeException.instance(ApiCodeHelper.USER.A0400()));
            DataPedigree lastChild = lastChildGetter.get(parentId);
            int childNumber = -1;
            if(lastChild != null){
                childNumber = DataPathHelper.parseLastNodeNumber(lastChild.getPedigree());
            }
            source.setFamilyId(parent.getFamilyId()).setParentId(parentId);
            source.setGeneration(parent.getGeneration() + 1);
            source.setPedigree(DataPathHelper.createPath(parent.getPedigree(),childNumber + 1));
        }else{
            source.setFamilyId(IdUtil.simpleUUID()).setParentId("");
            source.setGeneration(1);
            source.setPedigree(DataPathHelper.createPath(null ,1));
        }
    }

    /**
     * 是否为祖先
     * @param ancestor
     * @param dataPedigree
     * @return
     */
    public static boolean isAncestor(DataPedigree ancestor ,DataPedigree dataPedigree){
        if(!ancestor.getFamilyId().equals(dataPedigree.getFamilyId())){
            return false;
        }
        return dataPedigree.getPedigree().startsWith(ancestor.getPedigree());
    }

    @FunctionalInterface
    public interface ParentGetter{
        /**
         * 获取父级信息
         * @param parentId 父级id
         * @return
         */
        DataPedigree get(String parentId);
    }

    @FunctionalInterface
    public interface LastChildGetter{
        /**
         * 获取孩子数量
         * @param parentId 父级id
         * @return
         */
        DataPedigree get(String parentId);
    }
}
