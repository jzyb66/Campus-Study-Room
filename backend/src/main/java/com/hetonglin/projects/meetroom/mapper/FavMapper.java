package com.hetonglin.projects.meetroom.mapper;

import com.hetonglin.framework.core.mapper.ProjectBaseMapper;
import com.hetonglin.projects.meetroom.model.FavModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;


@Repository("MeetRoomFavMapper")
@Mapper
public interface FavMapper extends ProjectBaseMapper<FavModel> {
}
