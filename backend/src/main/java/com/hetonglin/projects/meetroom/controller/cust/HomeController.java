package com.hetonglin.projects.meetroom.controller.cust;

import cn.hutool.core.map.MapUtil;
import com.hetonglin.framework.annotation.LoginIgnore;
import com.hetonglin.framework.core.domain.ApiResult;
import com.hetonglin.framework.validate.DataCheck;
import com.hetonglin.projects.meetroom.service.cust.HomeService;
import com.hetonglin.projects.meetroom.service.cust.PublicService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController("MeetRoomHomeController")
public class HomeController extends BaseMyCustController {

    @Resource(name = "MeetRoomPublicService")
    PublicService publicService;

    @Resource(name = "MeetRoomHomeService")
    HomeService homeService;

    @LoginIgnore
    @RequestMapping(value = "/setup/get")
    public ApiResult getSetup(@RequestBody Map<String, Object> input) {
        // 数据校验
        String[] RULES = {
                "key:must|string"
        };
        DataCheck.check(input, RULES);

        // 业务
        String key = MapUtil.getStr(input, "key");
        String ret = publicService.getSetup(key);


        return ApiResult.success(ret);
    }


    @LoginIgnore
    @RequestMapping(value = "/home/list")
    public ApiResult getHomeList(@RequestBody Map<String, Object> input) {
        // 数据校验
        String[] RULES = {
        };
        DataCheck.check(input, RULES);

        // 业务
        Map<String, Object> ret = homeService.getHomeList();


        return ApiResult.success(ret);
    }

}
