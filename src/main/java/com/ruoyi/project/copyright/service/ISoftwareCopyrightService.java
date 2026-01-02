package com.ruoyi.project.copyright.service;

import java.util.List;
import com.ruoyi.project.copyright.domain.SoftwareCopyright;

/**
 * 软著信息 Service
 *
 * @author ruoyi
 */
public interface ISoftwareCopyrightService
{
    /**
     * 软著列表（关键词筛选）
     */
    List<SoftwareCopyright> selectList(String keyword);

    /**
     * 我的软著（关键词筛选）
     */
    List<SoftwareCopyright> selectMine(String keyword, Long ownerUserId);

    /**
     * 软著详情
     */
    SoftwareCopyright selectById(Long id);

    /**
     * 新增软著（提交）
     */
    int create(SoftwareCopyright softwareCopyright);
}

