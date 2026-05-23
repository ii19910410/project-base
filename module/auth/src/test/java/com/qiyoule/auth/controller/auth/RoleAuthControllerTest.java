package com.qiyoule.auth.controller.auth;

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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ComponentScan(basePackages = "com.qiyoule.auth")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Transactional
@Rollback
class RoleAuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,", ",,"})
    void testAddOne(String name, String notes) throws Exception {
        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/addOne")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResult(StrUtil.isNotBlank(name), response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testUpdateByUid(String name, String notes) throws Exception {
        RoleVo roleVo = mockInsertAndGet(name, notes);
        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/updateByUid/{uid}", roleVo.getUid())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testRemoveByUid(String name, String notes) throws Exception {
        RoleVo roleVo = mockInsertAndGet(name, notes);

        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/removeByUid/{uid}", roleVo.getUid())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    /**
     * 模拟插入数据并获取插入数据
     *
     * @param name
     * @return
     * @throws Exception
     */
    RoleVo mockInsertAndGet(String name, String notes) throws Exception {
        //模拟插入数据
        testAddOne(name, notes);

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

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testGetOneByUid(String name, String notes) throws Exception {
        RoleVo roleVo = mockInsertAndGet(name, notes);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/getOneByUid/{uid}", roleVo.getUid())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testQueryPage(String name, String notes) throws Exception {
        //模拟插入数据
        testAddOne(name, notes);

        //获取插入数据
        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/queryPage")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testQueryList(String name, String notes) throws Exception {
        mockInsertAndGet(name, notes);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testQueryRelation(String name, String notes) throws Exception {
        //创建角色
        RoleVo roleVo = mockInsertAndGet(name, notes);

        //创建用户与角色的关联
        AssignQuery assignQuery = new AssignQuery().setId(MockHelper.getMockUserId()).setAssignIds(Arrays.asList(roleVo.getUid()));
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/user/assignOrRemoveRole")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());

        //校验：获取用户角色
        RoleQuery roleQuery = new RoleQuery().setName(name).setNotes(notes);
        final MockHttpServletResponse response2 = mockMvc.perform(post("/auth/role/queryRelation")
                .content(JSONUtil.toJsonStr(roleQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        Result result = TestHelper.toResult(response2.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testQueryRelationByUserUid(String name, String notes) throws Exception {
        //创建角色
        RoleVo roleVo = mockInsertAndGet(name, notes);

        //创建用户与角色的关联
        AssignQuery assignQuery = new AssignQuery().setId(MockHelper.getMockUserId()).setAssignIds(Arrays.asList(roleVo.getUid()));
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/user/assignOrRemoveRole")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());

        //校验
        final MockHttpServletResponse response2 = mockMvc.perform(post("/auth/role/queryRelationByUserUid/{userUid}", MockHelper.getMockUserId())
                .content(JSONUtil.toJsonStr(new RoleQuery())).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        Result result = TestHelper.toResult(response2.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testQueryVisible(String name, String notes) throws Exception {
        //模拟插入数据
        mockInsertAndGet(name, notes);

        RoleQuery query = new RoleQuery().setName(name).setNotes(notes);
        String param = JSONUtil.toJsonStr(query);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/queryVisible")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testResetUserRelationShare(String name, String notes) throws Exception {
        //模拟插入数据
        RoleVo roleVo = mockInsertAndGet(name, notes);

        AssignQuery query = new AssignQuery().setId(MockHelper.getMockUserId()).setAssignIds(Arrays.asList(roleVo.getUid()));
        String param = JSONUtil.toJsonStr(query);

        final MockHttpServletResponse response = mockMvc.perform(post("/auth/role/resetUserRelationShare")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());

        // 校验
        final MockHttpServletResponse response2 = mockMvc.perform(post("/auth/role/queryVisible")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response2.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testAssignMenuPermissionAndRemoveOld(String name, String notes) throws Exception {
        //模拟插入数据
        RoleVo roleVo = mockInsertAndGet(name, notes);

        //模拟插入数据 ，菜单
        MenuPermissionQuery menuPermissionQuery = new MenuPermissionQuery().setName(name).setMenu(name);
        // Run the test
        final MockHttpServletResponse addOneResponse = mockMvc.perform(
                post("/auth/menu/addOne")
                        .content(JSONUtil.toJsonStr(menuPermissionQuery)).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(addOneResponse.getContentAsString());

        //获取插入数据 ，菜单
        MenuPermissionQuery query = new MenuPermissionQuery().setName(name).setMenu(name);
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

        MenuPermissionVo menuPermissionVo = JSONUtil.toBean(JSONUtil.toJsonStr(((List)result.getData()).get(0)) , MenuPermissionVo.class);

        // == 测试方法 ==
        //建立关联
        AssignQuery assignQuery = new AssignQuery().setId(roleVo.getUid()).setAssignIds(Arrays.asList(menuPermissionVo.getUid()));
        final MockHttpServletResponse mockHttpServletResponse = mockMvc.perform(post("/auth/role/assignMenuPermissionAndRemoveOld")
                .content(JSONUtil.toJsonStr(assignQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(mockHttpServletResponse.getContentAsString());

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
}
