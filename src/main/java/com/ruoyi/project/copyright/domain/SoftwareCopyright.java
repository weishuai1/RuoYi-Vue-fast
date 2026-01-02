package com.ruoyi.project.copyright.domain;

import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 软著信息（软件著作权）
 *
 * 面向“软著服务平台”基础功能：
 * - 软著列表
 * - 关键词筛选
 * - 我的软著
 *
 * @author ruoyi
 */
public class SoftwareCopyright extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 软著名称 */
    private String title;

    /** 关键词（逗号分隔，便于检索） */
    private String keywords;

    /** 登记号/受理号（可空） */
    private String regNo;

    /** 归属用户ID（sys_user.user_id） */
    private Long ownerUserId;

    /**
     * 状态（0待处理 1已完成）
     * 为了精简示例仅保留两个状态；如需更细可扩展字典。
     */
    private String status;

    /** 描述/备注（业务描述） */
    private String description;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getKeywords()
    {
        return keywords;
    }

    public void setKeywords(String keywords)
    {
        this.keywords = keywords;
    }

    public String getRegNo()
    {
        return regNo;
    }

    public void setRegNo(String regNo)
    {
        this.regNo = regNo;
    }

    public Long getOwnerUserId()
    {
        return ownerUserId;
    }

    public void setOwnerUserId(Long ownerUserId)
    {
        this.ownerUserId = ownerUserId;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }
}

