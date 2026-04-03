package com.hetonglin.projects.meetroom.mapper;

import com.hetonglin.framework.core.mapper.ProjectBaseMapper;
import com.hetonglin.projects.meetroom.model.UserModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Repository("MeetRoomUserMapper")
@Mapper
public interface UserMapper extends ProjectBaseMapper<UserModel> {
}
