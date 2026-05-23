package com.qiyoule.auth.controller.auth;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.qiyoule.auth.domain.query.AssignQuery;
import com.qiyoule.auth.domain.query.MenuPermissionQuery;
import com.qiyoule.auth.domain.query.RoleQuery;
import com.qiyoule.auth.domain.vo.MenuPermissionVo;
import com.qiyoule.auth.domain.vo.RoleVo;
import com.qiyoule.common.CommonHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.test.helper.MockHelper;
import com.qiyoule.test.helper.TestHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ComponentScan(basePackages = "com.qiyoule.auth")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Transactional
@Rollback
class MenuPermissionAuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1," ,"name2 , , ,," ,"name2 , ,user::getList ,,"})
    void testAddOne(String name ,String menu ,String permission ,Integer status ,String parentId) throws Exception {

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

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testUpdateByUid(String name ,String menu ,String permission ,Integer status) throws Exception {
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name, menu, permission, status ,null);
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name + "_update").setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/updateByUid/{uid}", menuPermissionVo.getUid())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testRemoveByUid(String name ,String menu ,String permission ,Integer status) throws Exception {
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name, menu, permission, status ,null);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/removeByUid/{uid}", menuPermissionVo.getUid())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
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
    MenuPermissionVo mockInsertAndGet(String name ,String menu ,String permission ,Integer status ,String parentId) throws Exception {
        //模拟插入数据
        testAddOne(name ,menu ,permission ,status ,parentId);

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

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name23 , ,user::getList ,"})
    void testGetOneByUid(String name ,String menu ,String permission ,Integer status) throws Exception {

        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name ,menu ,permission ,status ,null);

        // 获取指定uid的数据
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/getOneByUid/{uid}", menuPermissionVo.getUid())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryList(String name ,String menu ,String permission ,Integer status) throws Exception {
        mockInsertAndGet(name, menu, permission, status ,null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryPage(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        testAddOne(name ,menu ,permission ,status ,null);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryPage")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryListChildren(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name ,menu ,permission ,status ,null);
        //模拟插入子数据
        testAddOne(name ,menu ,permission ,status ,menuPermissionVo.getUid());

        //获取子数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status).setParentId(menuPermissionVo.getUid());
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryListChildren")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List)result.getData()).size() ==1 );
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryPageChildren(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name ,menu ,permission ,status ,null);
        //模拟插入子数据
        testAddOne(name ,menu ,permission ,status ,menuPermissionVo.getUid());


        //获取子数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status).setParentId(menuPermissionVo.getUid());
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryPageChildren")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryListNextChildren(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        testAddOne(name ,menu ,permission ,status,null);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryListNextChildren")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryPageNextChildren(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        testAddOne(name ,menu ,permission ,status ,null);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryPageNextChildren")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryListTopData(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        testAddOne(name, menu, permission, status ,null);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryListTopData")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List)result.getData()).size() ==1 );
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testQueryPageTopData(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟插入数据
        testAddOne(name, menu, permission, status ,null);

        //获取插入数据
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryPageTopData")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1"})
    void testQueryByRole(String name ,String menu ,String permission ,Integer status) throws Exception {
        RoleQuery roleQuery = new RoleQuery().setName(name).setNotes(menu);
        String param = JSONUtil.toJsonStr(roleQuery);
        final MockHttpServletResponse addRoleResponse = mockMvc.perform(post("/auth/role/addOne")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResult(StrUtil.isNotBlank(name), addRoleResponse.getContentAsString());

        //获取插入数据
        final MockHttpServletResponse getRoleResponse = mockMvc.perform(post("/auth/role/queryList")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(getRoleResponse.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
        RoleVo roleVo = JSONUtil.toBean(JSONUtil.toJsonStr(((List) result.getData()).get(0)), RoleVo.class);

        //模拟插入数据 ，菜单
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name ,menu ,permission ,status ,null);
        //建立关联
        AssignQuery assignQuery = new AssignQuery().setId(roleVo.getUid()).setAssignIds(Arrays.asList(menuPermissionVo.getUid()));
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/role/assignMenuPermissionAndRemoveOld")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());

        // == 测试方法 ==
        //校验角色关联菜单
        final MockHttpServletResponse response2 = mockMvc.perform(post("/auth/menu/queryByRole/{roleUid}", roleVo.getUid())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response2.getContentAsString());

        Result result2 = TestHelper.toResult(response2.getContentAsString());
        TestHelper.assertResultSuccess(result2);
        Assertions.assertTrue(result2.getData() != null && List.class.isAssignableFrom(result2.getData().getClass()));
        Assertions.assertTrue(((List) result2.getData()).size() == 1);
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1"})
    void testQueryVisible(String name ,String menu ,String permission ,Integer status) throws Exception {
        //模拟用户
        mockInsertAndGet(name, menu, permission, status ,null);
        MenuPermissionQuery query = new MenuPermissionQuery();
        query.setName(name).setMenu(menu).setPermission(permission).setStatus(status);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryVisible")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List)result.getData()).size() ==1 );
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1"})
    void testQueryRelation(String name ,String menu ,String permission ,Integer status) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc ,name ,menu);

        MenuPermissionQuery query = new MenuPermissionQuery();
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryRelation")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1"})
    void testQueryRelationByUserUid(String name ,String menu ,String permission ,Integer status) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc ,name ,menu);

        MenuPermissionQuery query = new MenuPermissionQuery();
        String param = JSONUtil.toJsonStr(query);
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/queryRelationByUserUid/{userUid}", MockHelper.getMockUserId())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menu1 ,user::addOne ,1" ,"name2 , , ," ,"name2 , ,user::getList ,"})
    void testResetUserRelationShare(String name ,String menu ,String permission ,Integer status) throws Exception {
        MenuPermissionVo menuPermissionVo = mockInsertAndGet(name, menu, permission, status ,null);

        AssignQuery query = new AssignQuery().setId(MockHelper.getMockUserId()).setAssignIds(Arrays.asList(menuPermissionVo.getUid()));
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/menu/resetUserRelationShare")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @Test
    void testResetMenuPedigree() throws Exception {
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/auth/menu/resetPedigree")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }
}
