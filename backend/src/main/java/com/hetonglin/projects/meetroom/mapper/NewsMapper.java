package com.hetonglin.projects.meetroom.mapper;

import com.hetonglin.framework.core.mapper.ProjectBaseMapper;
import com.hetonglin.projects.meetroom.model.NewsModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Repository("MeetRoomNewsMapper")
@Mapper
public interface NewsMapper extends ProjectBaseMapper<NewsModel> {
}
