package com.ruoyi.ai.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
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
import com.ruoyi.system.domain.AvuCustomerPointLog;
import com.ruoyi.system.service.IAvuCustomerPointLogService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户积分日志Controller
 *
 * @author ruoyi
 * @date 2025-08-03
 */
@RestController
@RequestMapping("/ai/pointLog")
public class AvuCustomerPointLogController extends BaseController
{
    @Autowired
    private IAvuCustomerPointLogService avuCustomerPointLogService;

    /**
     * 查询客户积分日志列表
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(AvuCustomerPointLog avuCustomerPointLog)
    {
        startPage();
        LoginUser loginUser = SecurityUtils.getLoginUser();
        avuCustomerPointLog.setCustomerId(loginUser.getUserId());
        List<AvuCustomerPointLog> list = avuCustomerPointLogService.selectAvuCustomerPointLogList(avuCustomerPointLog);
        return getDataTable(list);
    }

    /**
     * 导出客户积分日志列表
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:export')")
    @Log(title = "客户积分日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AvuCustomerPointLog avuCustomerPointLog)
    {
        List<AvuCustomerPointLog> list = avuCustomerPointLogService.selectAvuCustomerPointLogList(avuCustomerPointLog);
        ExcelUtil<AvuCustomerPointLog> util = new ExcelUtil<AvuCustomerPointLog>(AvuCustomerPointLog.class);
        //util.exportExcel(response, list, "客户积分日志数据");
        util.exportExcel(response, list, "Customer Point Log Data");
    }

    /**
     * 获取客户积分日志详细信息
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(avuCustomerPointLogService.selectAvuCustomerPointLogById(id));
    }

    /**
     * 新增客户积分日志
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:add')")
    @Log(title = "客户积分日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AvuCustomerPointLog avuCustomerPointLog)
    {   logger.debug("add avuCustomerPointLog: " + avuCustomerPointLog);
        return toAjax(avuCustomerPointLogService.insertAvuCustomerPointLog(avuCustomerPointLog));
    }

    /**
     * 修改客户积分日志
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:edit')")
    @Log(title = "客户积分日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AvuCustomerPointLog avuCustomerPointLog)
    {
        return toAjax(avuCustomerPointLogService.updateAvuCustomerPointLog(avuCustomerPointLog));
    }

    /**
     * 删除客户积分日志
     */
    @PreAuthorize("@ss.hasPermi('ai:pointLog:remove')")
    @Log(title = "客户积分日志", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(avuCustomerPointLogService.deleteAvuCustomerPointLogByIds(ids));
    }
}
