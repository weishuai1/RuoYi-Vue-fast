package com.ruoyi.project.copyright.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.copyright.domain.SoftwareCopyright;
import com.ruoyi.project.copyright.mapper.SoftwareCopyrightMapper;
import com.ruoyi.project.copyright.service.ISoftwareCopyrightService;

/**
 * 软著信息 Service 实现
 *
 * @author ruoyi
 */
@Service
public class SoftwareCopyrightServiceImpl implements ISoftwareCopyrightService
{
    @Autowired
    private SoftwareCopyrightMapper softwareCopyrightMapper;

    @Override
    public List<SoftwareCopyright> selectList(String keyword)
    {
        return softwareCopyrightMapper.selectSoftwareCopyrightList(keyword, null);
    }

    @Override
    public List<SoftwareCopyright> selectMine(String keyword, Long ownerUserId)
    {
        return softwareCopyrightMapper.selectSoftwareCopyrightList(keyword, ownerUserId);
    }

    @Override
    public SoftwareCopyright selectById(Long id)
    {
        return softwareCopyrightMapper.selectSoftwareCopyrightById(id);
    }

    @Override
    public int create(SoftwareCopyright softwareCopyright)
    {
        softwareCopyright.setCreateTime(DateUtils.getNowDate());
        return softwareCopyrightMapper.insertSoftwareCopyright(softwareCopyright);
    }
}

