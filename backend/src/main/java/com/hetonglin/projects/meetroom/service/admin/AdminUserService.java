package com.hetonglin.projects.meetroom.service.admin;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hetonglin.framework.core.domain.PageParams;
import com.hetonglin.framework.core.domain.PageResult;
import com.hetonglin.framework.core.mapper.Where;
import com.hetonglin.projects.meetroom.mapper.UserMapper;
import com.hetonglin.projects.meetroom.model.UserModel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Notes: 用户管理业务逻辑
 * @Author: hetonglin0730 (weixin)
 * @Date:  12/15 12:10
 * @Ver: ccminicloud-framework 3.2.1
 */


@Service("MeetRoomAdminUserService")
public class AdminUserService extends BaseMyAdminService {


    @Resource(name = "MeetRoomUserMapper")
    private UserMapper userMapper;


    /**
     * 用户列表
     */
    public PageResult getAdminUserList(PageParams pageRequest) {

        Where<UserModel> where = new Where<>();

        // 关键字查询
        String search = pageRequest.getSearch();
        if (StrUtil.isNotEmpty(search)) {
            where.and(wrapper -> {
                wrapper.or().like("USER_NAME", search);
                wrapper.or().like("USER_ACCOUNT", search);
            });
        }

        // 条件查询
        String sortType = pageRequest.getSortType();
        String sortVal = pageRequest.getSortVal();
        if (StrUtil.isNotEmpty(sortType) && StrUtil.isNotEmpty(sortVal)) {
            switch (sortType) {
                case "status": {
                    where.eq("USER_STATUS", Convert.toInt(sortVal));
                    break;
                }
                case "sort": {
                    where.fmtOrderBySort(sortVal, "");
                    break;
                }
            }

        }

        // 排序
        where.orderByDesc("USER_ID");


        Page page = new Page(pageRequest.getPage(), pageRequest.getSize());
        return userMapper.getPageList(page, where, "*");
    }

    /**
     * 删除用户
     */
    public void delUser(long id) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }


    /**
     * 获取单个用户
     */
    public Map<String, Object> getUserDetail(long id) {
        return userMapper.getOneMap(id);
    }

    /**
     * 修改用户状态
     */
    public void statusUser(long id, int status) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }


    /**
     * 重置用户密码
     */
    public void editUserPwd(long id, String pwd) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }


    /**
     * 导出名单
     */
    public Map<String, Object> exportUserJoinExcel(String fmt) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");

        return null;
    }


}
