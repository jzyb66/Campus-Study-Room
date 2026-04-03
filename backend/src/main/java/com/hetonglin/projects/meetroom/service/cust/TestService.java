package com.hetonglin.projects.meetroom.service.cust;

import com.hetonglin.projects.meetroom.mapper.MeetJoinMapper;
import com.hetonglin.projects.meetroom.mapper.MeetMapper;
import com.hetonglin.projects.meetroom.mapper.UserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Notes: 活动模块业务逻辑
 * @Author: hetonglin0730 (weixin)
 * @Date:  3/7 5:41
 * @Ver: ccminicloud-framework 3.2.1
 */

@Service("MeetRoomTestService")
public class TestService extends BaseMyCustService {

    @Resource(name = "MeetRoomMeetMapper")
    private MeetMapper meetMapper;

    @Resource(name = "MeetRoomMeetJoinMapper")
    private MeetJoinMapper meetJoinMapper;

    @Resource(name = "MeetRoomUserMapper")
    private UserMapper userMapper;


    public void test() {

    }

}
