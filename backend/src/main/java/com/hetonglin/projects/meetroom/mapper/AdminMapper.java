package com.hetonglin.projects.meetroom.mapper;

import com.hetonglin.framework.core.mapper.ProjectBaseMapper;
import com.hetonglin.projects.meetroom.model.AdminModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Repository("MeetRoomAdminMapper")
@Mapper
public interface AdminMapper extends ProjectBaseMapper<AdminModel> {
}
