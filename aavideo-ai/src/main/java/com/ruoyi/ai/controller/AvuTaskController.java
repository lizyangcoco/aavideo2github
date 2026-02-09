package com.ruoyi.ai.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.ai.service.AvuTaskService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.ai.domain.AvuTask;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 任务请求Controller
 *
 * @author ruoyi
 * @date 2025-08-10
 */
@RestController
@RequestMapping("/ai/task")
public class AvuTaskController extends BaseController
{
    @Autowired
    private AvuTaskService avuTaskService;

    /**
     * 查询任务请求列表
     */
    @PreAuthorize("@ss.hasPermi('ai:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(AvuTask avuTask)
    {
        startPage();
        avuTask.setUserId(getLoginUser().getUserId());

        List<AvuTask> list = avuTaskService.selectAvuTaskList(avuTask);
        return getDataTable(list);
    }

    /**
     * 导出任务请求列表
     */
    @PreAuthorize("@ss.hasPermi('ai:task:export')")
    @Log(title = "任务请求", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AvuTask avuTask)
    {
        List<AvuTask> list = avuTaskService.selectAvuTaskList(avuTask);
        ExcelUtil<AvuTask> util = new ExcelUtil<AvuTask>(AvuTask.class);
        //util.exportExcel(response, list, "任务请求数据");
        util.exportExcel(response, list, "Task Request Data");
    }

    /**
     * 获取任务请求详细信息
     */
    @PreAuthorize("@ss.hasPermi('ai:task:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(avuTaskService.selectAvuTaskById(id));
    }

    /**
     * 新增任务请求
     */
    @PreAuthorize("@ss.hasPermi('ai:task:add')")
    @Log(title = "任务请求", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AvuTask avuTask)
    {
        return toAjax(avuTaskService.insertAvuTask(avuTask));
    }

    /**
     * 修改任务请求
     */
    @PreAuthorize("@ss.hasPermi('ai:task:edit')")
    @Log(title = "任务请求", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AvuTask avuTask)
    {
        return toAjax(avuTaskService.updateAvuTask(avuTask));
    }

    /**
     * 删除任务请求
     */
    @PreAuthorize("@ss.hasPermi('ai:task:remove')")
    @Log(title = "任务请求", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(avuTaskService.deleteAvuTaskByIds(ids));
    }
}
