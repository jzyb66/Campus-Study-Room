package com.hetonglin.projects.meetroom.service.admin;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hetonglin.framework.core.domain.PageParams;
import com.hetonglin.framework.core.domain.PageResult;
import com.hetonglin.framework.core.mapper.Where;
import com.hetonglin.projects.meetroom.mapper.MeetJoinMapper;
import com.hetonglin.projects.meetroom.mapper.MeetMapper;
import com.hetonglin.projects.meetroom.model.MeetJoinModel;
import com.hetonglin.projects.meetroom.model.MeetModel;
import com.hetonglin.projects.meetroom.service.cust.MeetService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Notes: 活动业务逻辑
 * @Author: hetonglin0730 (weixin)
 * @Date:  7/15 12:10
 * @Ver: ccminicloud-framework 3.2.1
 */


@Service("MeetRoomAdminMeetService")
public class AdminMeetService extends BaseMyAdminService {


    @Resource(name = "MeetRoomMeetMapper")
    private MeetMapper meetMapper;

    @Resource(name = "MeetRoomMeetJoinMapper")
    private MeetJoinMapper meetJoinMapper;

    @Resource(name = "MeetRoomMeetService")
    private MeetService meetService;


    /**
     * 添加活动 (新增自习室)
     */
    public long insertMeet(MeetModel meet) {
        // 自动补全基础数据
        meet.setMeetStatus(1); // 默认开启状态
        meet.setAddTime(System.currentTimeMillis()); // 设置创建时间

        // 👇 新增这一行：给 MEET_DAYS 字段赋一个默认的空数组/字符串
        meet.setMeetDays("[]");

        // 调用 MyBatis-Plus 的插入方法
        meetMapper.insert(meet);
        return meet.getMeetId();
    }

    /**
     * 修改活动 (编辑自习室)
     */
    public void editMeet(MeetModel meet) {
        // 调用 MyBatis-Plus 的根据 ID 更新方法
        meetMapper.updateById(meet);
    }

    /**
     * 设置预约天数
     */
    public void setMeetDays(long meetId, String days) {

        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");

    }


    /**
     * 活动列表
     */
    public PageResult getAdminMeetList(PageParams pageRequest) {

        Where<MeetModel> where = new Where<>();

        // 关键字查询
        String search = pageRequest.getSearch();
        if (StrUtil.isNotEmpty(search)) {
            where.and(wrapper -> {
                wrapper.or().like("MEET_TITLE", search);
            });
        }

        // 条件查询
        String sortType = pageRequest.getSortType();
        String sortVal = pageRequest.getSortVal();
        if (StrUtil.isNotEmpty(sortType) && StrUtil.isNotEmpty(sortVal)) {
            switch (sortType) {
                case "cateId": {
                    where.eq("MEET_CATE_ID", Convert.toLong(sortVal));
                    break;
                }
                case "status": {
                    where.eq("MEET_STATUS", Convert.toInt(sortVal));
                    break;
                }
                case "vouch": {
                    where.eq("MEET_VOUCH", 1);
                    break;
                }
                case "top": {
                    where.eq("MEET_ORDER", 0);
                    break;
                }
                case "sort": {
                    logger.info("SortVal" + sortVal);
                    where.fmtOrderBySort(sortVal, "");
                    break;
                }
            }

        }

        // 排序
        where.orderByAsc("MEET_ORDER");
        where.orderByDesc("MEET_ID");


        Page page = new Page(pageRequest.getPage(), pageRequest.getSize());
        return meetMapper.getPageList(page, where, "*");
    }

    /**
     * 活动报名名单
     */
    public PageResult getAdminMeetJoinList(PageParams pageRequest) {

        Where<MeetJoinModel> where = new Where<>();


        long meetId = pageRequest.getParamLong("meetId");
        where.eq("MEET_JOIN_MEET_ID", meetId);

        // 关键字查询
        String search = pageRequest.getSearch();
        if (StrUtil.isNotEmpty(search)) {
            if (search.length() == 21 && search.contains("#")) {
                // 日期查询
                String[] arr = search.split("#");
                where.between("MEET_JOIN_DAY", arr[0], arr[1]);
            } else {
                where.and(wrapper -> {
                    wrapper.or().like("MEET_JOIN_OBJ", search);
                });
            }

        }

        // 条件查询
        String sortType = pageRequest.getSortType();
        String sortVal = pageRequest.getSortVal();
        if (StrUtil.isNotEmpty(sortType) && StrUtil.isNotEmpty(sortVal)) {
            switch (sortType) {
                case "check": {
                    where.eq("MEET_JOIN_IS_CHECK", Convert.toInt(sortVal));
                    break;
                }
                case "status": {
                    where.eq("MEET_JOIN_STATUS", Convert.toInt(sortVal));
                    break;
                }
                case "sort": {
                    logger.info("SortVal" + sortVal);
                    where.fmtOrderBySort(sortVal, "");
                    break;
                }
            }

        }

        // 排序
        where.orderByDesc("MEET_JOIN_ID");


        Page page = new Page(pageRequest.getPage(), pageRequest.getSize());
        return meetJoinMapper.getPageList(page, where, "*");
    }

    /**
     * 删除活动 (删除自习室)
     */
    public void delMeet(long id) {
        // 调用 MyBatis-Plus 的根据 ID 删除方法
        meetMapper.deleteById(id);
    }

    /**
     * 删除活动报名
     */
    public void delMeetJoin(long meetJoinId) {

        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");

    }


    /**
     * 获取单个预约
     */
    public Map<String, Object> getMeetDetail(long id) {
        return meetMapper.getOneMap(id);
    }

    /**
     * 修改预约状态 (启用/停用开关)
     */
    public void statusMeet(long id, int status) {
        MeetModel meet = new MeetModel();
        meet.setMeetId(id);
        meet.setMeetStatus(status);
        // 只更新状态字段
        meetMapper.updateById(meet);
    }


    /**
     * 管理员按钮核销
     */
    public void checkinMeetJoin(long meetJoinId, int flag) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }

    /**
     * 修改排序
     */
    public void orderMeet(long id, int order) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }


    /**
     * 首页设定
     */
    public void vouchMeet(long id, int vouch) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }

    /**
     * 导出名单
     */
    public Map<String, Object> exportMeetJoinExcel(long meetId, String start, String end) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
        return null;
    }

    /**
     * 清空名单
     */
    public void clearMeetAll(long meetId) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }

    /**
     * 管理员扫码核销
     */
    public void scanMeetJoin(long meetId, String code) {
        appError("{校园自习}该功能暂不开放，如有需要请加作者微信：hetonglin0730");
    }


}
