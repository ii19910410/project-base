package com.qiyoule.auth.controller.share;

import cn.hutool.json.JSONUtil;
import com.qiyoule.common.core.util.MapUtil;
import com.qiyoule.common.core.util.PatternUtil;
import com.qiyoule.common.security.constant.SecurityConstant;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.common.web.result.ResultHelper;
import com.qiyoule.test.helper.MockHelper;
import com.qiyoule.test.helper.TestHelper;
import org.junit.jupiter.api.BeforeEach;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ComponentScan(basePackages = "com.qiyoule.auth")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Transactional
@Rollback
class UserShareControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {"13100112233" ,"123","12345678911"})
    void testRegisterPhone(String phone) throws Exception {
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/register/sms")
                        .param("phone", phone)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaSms").certificateContent(phone).build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(PatternUtil.isPhone(phone) ,response.getContentAsString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"test@qq.com" ,"123","test@163.com"})
    void testRegisterMail(String mail) throws Exception {
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/register/mail")
                        .param("mail", mail)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaMail").certificateContent(mail).build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(PatternUtil.isMail(mail) ,response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"test@qq.com ,123456" ,"aa ,123" ,"bb123456 ,12"})
    void testRegisterUsername(String username ,String password) throws Exception {
        String content = JSONUtil.toJsonStr(MapUtil.builder().put("username" ,username).put("password" ,password).build());
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/register/username")
                        .content(content)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captcha").build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(username.length() > 6 && password.length() > 5 ,response.getContentAsString());
    }

    @ParameterizedTest
    @CsvSource({"test@qq.com ,123456" ,"aa ,123" ,"bb123456 ,12"})
    void testLoginUsername(String username ,String password) throws Exception {
        testRegisterUsername(username ,password);

        String content = JSONUtil.toJsonStr(MapUtil.builder().put("username" ,username).put("password" ,password).build());
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/login/username")
                        .content(content)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captcha").build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(username.length() > 6 && password.length() > 5 ,response.getContentAsString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"test@qq.com" ,"123","test@163.com"})
    void testLoginMail(String mail) throws Exception {
        testRegisterMail(mail);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/login/mail")
                        .param("mail", mail)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaMail").certificateContent(mail).build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(PatternUtil.isMail(mail) ,response.getContentAsString());
    }

    @ParameterizedTest
    @ValueSource(strings = {"13100112233" ,"123","12345678911"})
    void testLoginPhone(String phone) throws Exception {
        testRegisterPhone(phone);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                post("/share/user/login/phone")
                        .param("phone", phone)
                        .with(MockHelper.builder().mockMvc(mockMvc).certificateType("captchaSms").certificateContent(phone).build()::mockVisitorAndCertificate)
                        .accept(MediaType.APPLICATION_JSON)
        ).andDo(MockMvcResultHandlers.print()).andExpect(status().isOk()).andReturn().getResponse();

        TestHelper.assertResult(PatternUtil.isPhone(phone) ,response.getContentAsString());
    }
}
