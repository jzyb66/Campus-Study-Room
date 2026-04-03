package com.hetonglin.projects.meetroom.controller.cust;

import cn.hutool.core.map.MapUtil;
import com.hetonglin.framework.annotation.LoginIgnore;
import com.hetonglin.framework.core.domain.ApiResult;
import com.hetonglin.projects.meetroom.service.cust.TestService;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Notes: 资讯模块
 * @Author: hetonglin0730 (weixin)
 * @Date:  3/7 5:57
 * @Ver: ccminicloud-framework 3.2.1
 */


@RestController("MeetRoomTestController")
public class TestController extends BaseMyCustController {

    @Resource(name = "MeetRoomTestService")
    TestService testService;

    @LoginIgnore
    @RequestMapping(value = "/test")
    public ApiResult test(@RequestBody Map<String, Object> input, @RequestAttribute long userId) {


        testService.test();
        return ApiResult.success(MapUtil.of("msg","xxx>>>>>"));
    }


}
