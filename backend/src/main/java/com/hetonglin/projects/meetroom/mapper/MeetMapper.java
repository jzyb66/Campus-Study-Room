package com.hetonglin.projects.meetroom.mapper;

import com.hetonglin.framework.core.mapper.ProjectBaseMapper;
import com.hetonglin.projects.meetroom.model.MeetModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;


@Repository("MeetRoomMeetMapper")
@Mapper
public interface MeetMapper extends ProjectBaseMapper<MeetModel> {
}
