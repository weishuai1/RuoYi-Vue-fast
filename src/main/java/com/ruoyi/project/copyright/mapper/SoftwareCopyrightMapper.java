package com.ruoyi.project.copyright.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.copyright.domain.SoftwareCopyright;

/**
 * 软著信息 Mapper
 *
 * @author ruoyi
 */
public interface SoftwareCopyrightMapper
{
    /**
     * 查询软著列表（支持关键词筛选、可选按归属用户过滤）
     *
     * @param keyword 关键词（匹配 title/keywords/reg_no）
     * @param ownerUserId 归属用户ID（为null表示不过滤）
     * @return 软著列表
     */
    List<SoftwareCopyright> selectSoftwareCopyrightList(@Param("keyword") String keyword,
            @Param("ownerUserId") Long ownerUserId);

    /**
     * 根据ID查询软著
     */
    SoftwareCopyright selectSoftwareCopyrightById(@Param("id") Long id);

    /**
     * 新增软著
     */
    int insertSoftwareCopyright(SoftwareCopyright softwareCopyright);
}

