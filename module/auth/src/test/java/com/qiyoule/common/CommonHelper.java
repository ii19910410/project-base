package com.qiyoule.common;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.qiyoule.auth.domain.query.AssignQuery;
import com.qiyoule.auth.domain.query.MenuPermissionQuery;
import com.qiyoule.auth.domain.query.RoleQuery;
import com.qiyoule.auth.domain.vo.MenuPermissionVo;
import com.qiyoule.auth.domain.vo.RoleVo;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.test.helper.MockHelper;
import com.qiyoule.test.helper.TestHelper;
import org.junit.jupiter.api.Assertions;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 关联帮助类
 * @author huwei
 * @date 2024/2/27 14:53
 */
public class CommonHelper {

    public static void testAddOneRole(MockMvc mockMvc, String name, String notes) throws Exception {
        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/addOne")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResult(StrUtil.isNotBlank(name), response.getContentAsString());
    }


    public static void testAddOneMenuPermission(MockMvc mockMvc, String name ,String menu ,String permission ,Integer status ,String parentId) throws Exception {

        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status).setParentId(parentId);
        String param = JSONUtil.toJsonStr(query);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/auth/menu/addOne")
                        .content(param).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    /**
     * 模拟插入数据并获取插入数据
     * @param name
     * @param menu
     * @param permission
     * @param status
     * @return
     * @throws Exception
     */
    public static MenuPermissionVo mockInsertAndGetMenuPermission(MockMvc mockMvc, String name , String menu , String permission , Integer status , String parentId) throws Exception {
        //模拟插入数据
        testAddOneMenuPermission(mockMvc ,name ,menu ,permission ,status ,parentId);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryList")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List)result.getData()).size() ==1 );

        return JSONUtil.toBean(JSONUtil.toJsonStr(((List)result.getData()).get(0)) , MenuPermissionVo.class);
    }


    public static void createRoleAndMenuPermission(MockMvc mockMvc, String roleUid ,List<String> menuPermissionUids) throws Exception {
        //建立关联
        AssignQuery assignQuery = new AssignQuery().setId(roleUid).setAssignIds(menuPermissionUids);
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/role/assignMenuPermissionAndRemoveOld")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());
    }

    /**
     * 模拟插入数据并获取插入数据
     *
     * @param name
     * @return
     * @throws Exception
     */
    public static RoleVo mockInsertAndGetRoleVo(MockMvc mockMvc, String name, String notes) throws Exception {
        //模拟插入数据
        testAddOneRole(mockMvc ,name, notes);

        //获取插入数据
        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/queryList")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);

        return JSONUtil.toBean(JSONUtil.toJsonStr(((List) result.getData()).get(0)), RoleVo.class);
    }

    /**
     * 创建用户与角色与权限的关联
     * @param mockMvc
     * @param roleName
     * @param menuPermission
     * @throws Exception
     */
    public static void createUserAndRoleAndMenuPermission(MockMvc mockMvc, String roleName ,String menuPermission)throws Exception{
        //创建菜单
        MenuPermissionVo menuPermissionVo = mockInsertAndGetMenuPermission(mockMvc,roleName ,menuPermission ,menuPermission ,1 ,null);
        //创建角色
        RoleVo roleVo = mockInsertAndGetRoleVo(mockMvc ,roleName, null);
        //创建角色与菜单的关联
        createRoleAndMenuPermission(mockMvc,roleVo.getUid() , Arrays.asList(menuPermissionVo.getUid()));

        //创建用户与角色的关联
        AssignQuery assignQuery = new AssignQuery().setId(MockHelper.getMockUserId()).setAssignIds(Arrays.asList(roleVo.getUid()));
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/user/assignOrRemoveRole")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());
    }

}
