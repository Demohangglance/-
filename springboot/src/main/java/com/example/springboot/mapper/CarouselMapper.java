package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Carousel;
import com.example.springboot.entity.Goods;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CarouselMapper extends BaseMapper<Carousel> {

}