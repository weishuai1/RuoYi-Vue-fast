package com.ruoyi.project.copyright.controller;

import java.util.List;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.framework.web.page.TableDataInfo;
import com.ruoyi.project.copyright.domain.SoftwareCopyright;
import com.ruoyi.project.copyright.service.ISoftwareCopyrightService;

/**
 * 软著服务平台 - 小程序端接口
 *
 * 说明：
 * - 若依默认除 /login 等外均需要携带 token（Authorization 头）。
 * - 本Controller不加 @PreAuthorize，表示只要登录即可访问。
 *
 * @author ruoyi
 */
@Validated
@RestController
@RequestMapping("/app/copyright")
public class SoftwareCopyrightController extends BaseController
{
    @Autowired
    private ISoftwareCopyrightService softwareCopyrightService;

    /**
     * 软著列表（支持关键词筛选）
     */
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(value = "keyword", required = false) String keyword)
    {
        startPage();
        List<SoftwareCopyright> list = softwareCopyrightService.selectList(keyword);
        return getDataTable(list);
    }

    /**
     * 我的软著（支持关键词筛选）
     */
    @GetMapping("/mine")
    public TableDataInfo mine(@RequestParam(value = "keyword", required = false) String keyword)
    {
        startPage();
        List<SoftwareCopyright> list = softwareCopyrightService.selectMine(keyword, getUserId());
        return getDataTable(list);
    }

    /**
     * 软著详情
     */
    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable("id") Long id)
    {
        return success(softwareCopyrightService.selectById(id));
    }

    /**
     * 提交软著（创建我的软著）
     */
    @PostMapping
    public AjaxResult create(@Valid @RequestBody SoftwareCopyrightCreateRequest req)
    {
        SoftwareCopyright entity = new SoftwareCopyright();
        entity.setTitle(req.getTitle());
        entity.setKeywords(req.getKeywords());
        entity.setRegNo(req.getRegNo());
        entity.setDescription(req.getDescription());
        entity.setOwnerUserId(getUserId());
        entity.setCreateBy(getUsername());
        entity.setStatus("0");

        softwareCopyrightService.create(entity);
        return success(entity);
    }

    /**
     * 创建请求体（精简字段，便于小程序端提交）
     */
    public static class SoftwareCopyrightCreateRequest
    {
        @NotBlank(message = "软著名称不能为空")
        private String title;

        /** 关键词（可空） */
        private String keywords;

        /** 登记号/受理号（可空） */
        private String regNo;

        /** 描述（可空） */
        private String description;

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

        public String getDescription()
        {
            return description;
        }

        public void setDescription(String description)
        {
            this.description = description;
        }
    }
}

