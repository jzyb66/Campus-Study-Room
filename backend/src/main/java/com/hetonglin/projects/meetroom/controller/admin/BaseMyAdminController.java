package com.hetonglin.projects.meetroom.controller.admin;

import com.hetonglin.framework.core.platform.controller.BaseAdminController;
import com.hetonglin.projects.meetroom.service.admin.AdminMgrService;

import javax.annotation.Resource;

/**
 * @Notes: 本项目管理系统控制器基类
 * @Author: hetonglin0730 (weixin)
 * @Date:  2/16 14:11
 * @Ver: ccminicloud-framework 3.2.1
 */
public class BaseMyAdminController extends BaseAdminController {
    @Resource(name = "MeetRoomAdminMgrService")
    private AdminMgrService adminMgrService;

}
