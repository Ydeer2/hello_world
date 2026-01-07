package com.hewo.hw.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hewo.hw.domain.po.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    User findByUsername(String username);
}