package com.qiyoule.auth.controller.auth;

import cn.hutool.json.JSONUtil;
import com.qiyoule.auth.domain.query.RoleQuery;
import com.qiyoule.auth.domain.query.UserQuery;
import com.qiyoule.auth.domain.vo.UserInfoVo;
import com.qiyoule.common.CommonHelper;
import com.qiyoule.common.core.domain.query.KeysQuery;
import com.qiyoule.common.core.util.PatternUtil;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.test.helper.MockHelper;
import com.qiyoule.test.helper.TestHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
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
class UserAuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({"name0011,notes0011 ,13100112258", "name0022 ,,"})
    void testCreateUser(String username, String password ,String phone ) throws Exception {
        UserQuery userQuery = new UserQuery().setUsername(username).setPassword(password).setPhone(phone);
        String param = JSONUtil.toJsonStr(userQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/create")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name0011,notes0011 ,13100112258", "name0022 ,,"})
    void testUpdateByUid(String username, String password ,String phone ) throws Exception {
        testCreateUser(username, password, phone);
        UserQuery userQuery = new UserQuery().setUsername(username + "_update").setNickname("nickname_update");
        String param = JSONUtil.toJsonStr(userQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/update/{userUid}", MockHelper.getMockUserId())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name0011,notes0011 ,13100112258", "name0022 ,,"})
    void testMarkDelete(String username, String password ,String phone ) throws Exception {
        testCreateUser(username, password, phone);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/markDelete/{userUid}", MockHelper.getMockUserId())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name0011,notes0011 ,13100112258", "name0022 ,,"})
    void testRemove(String username, String password ,String phone ) throws Exception {
        testCreateUser(username, password, phone);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/remove/{userUid}", MockHelper.getMockUserId())
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name0011,notes0011 ,13100112258", "name0022 ,,"})
    void testQueryPage(String username, String password ,String phone ) throws Exception {
        testCreateUser(username, password, phone);
        UserQuery userQuery = new UserQuery().setUsername(username);
        String param = JSONUtil.toJsonStr(userQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/queryPage")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menuPermission ", "name2 ,menuPermission2"})
    void testAuthAndByUserUid(String name, String menuPermission) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc,name ,menuPermission);

        KeysQuery keysQuery = new KeysQuery().setList(Arrays.asList(menuPermission));
        String param = JSONUtil.toJsonStr(keysQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/authAnd/{userUid}", MockHelper.getMockUserId())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menuPermission ", "name2 ,menuPermission2"})
    void testAuthOrByUserUid(String name, String menuPermission) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc,name ,menuPermission);

        KeysQuery keysQuery = new KeysQuery().setList(Arrays.asList(menuPermission));
        String param = JSONUtil.toJsonStr(keysQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/authOr/{userUid}", MockHelper.getMockUserId())
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menuPermission ", "name2 ,menuPermission2"})
    void testAuthAnd(String name, String menuPermission) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc,name ,menuPermission);

        KeysQuery keysQuery = new KeysQuery().setList(Arrays.asList("1"));
        String param = JSONUtil.toJsonStr(keysQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/authAnd")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,menuPermission ", "name2 ,menuPermission2"})
    void testAuthOr(String name, String menuPermission) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc ,name ,menuPermission);

        //测试
        KeysQuery keysQuery = new KeysQuery().setList(Arrays.asList(menuPermission));
        String param = JSONUtil.toJsonStr(keysQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/authOr")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"name1,notes1 ", "name2 ,"})
    void testAssignOrRemoveRole(String name, String notes) throws Exception {
        CommonHelper.createUserAndRoleAndMenuPermission(mockMvc ,name ,name);

        //校验：获取用户角色
        RoleQuery roleQuery = new RoleQuery().setName(name);
        final MockHttpServletResponse response2 = mockMvc.perform(post("/auth/role/queryRelation")
                .content(JSONUtil.toJsonStr(roleQuery)).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        Result result = TestHelper.toResult(response2.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null && List.class.isAssignableFrom(result.getData().getClass()));
        Assertions.assertTrue(((List) result.getData()).size() == 1);
    }

    @Test
    void testRefreshToken( ) throws Exception {
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/refresh/token")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    UserInfoVo getCurrent() throws Exception {
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/query/current")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        Result result = TestHelper.toResult(response.getContentAsString());
        TestHelper.assertResultSuccess(result);
        Assertions.assertTrue(result.getData() != null);
        return JSONUtil.toBean(JSONUtil.toJsonStr(result.getData()) ,UserInfoVo.class);
    }

    @Test
    void testQueryCurrent() throws Exception {
        getCurrent();
    }

    @Test
    void testUpdate() throws Exception {
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/updateNickname")
                .param("nickname", "nickname_update")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"18323110012" ,"1832"})
    void testUpdatePhone(String phone) throws Exception {
        UserQuery userQuery = new UserQuery().setPhone(phone);
        String param = JSONUtil.toJsonStr(userQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/updatePhone")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaSms").certificateContent(phone).build()::mockUserAndCertificate))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResult(PatternUtil.isPhone(phone),response.getContentAsString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"a123@qq.com" ,"1832"})
    void testUpdateMail(String mail) throws Exception {
        UserQuery userQuery = new UserQuery().setMail(mail);
        String param = JSONUtil.toJsonStr(userQuery);
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/updateMail")
                .content(param).contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaMail").certificateContent(mail).build()::mockUserAndCertificate))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResult(PatternUtil.isMail(mail),response.getContentAsString());
    }

    @Test
    void testCancel() throws Exception {
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/cancel")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUserAndCertificate))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());

    }

    @Test
    void testLogout() throws Exception {
        final MockHttpServletResponse response = mockMvc.perform(post("/auth/user/logout")
                .accept(MediaType.APPLICATION_JSON).with(MockHelper.builder().mockMvc(mockMvc).build()::mockUser))
                .andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();
        TestHelper.assertResultSuccess(response.getContentAsString());
    }
}
