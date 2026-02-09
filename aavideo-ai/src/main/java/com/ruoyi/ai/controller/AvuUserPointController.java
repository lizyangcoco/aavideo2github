package com.ruoyi.ai.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.ai.service.IAvuCustomerService;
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
import com.ruoyi.system.domain.AvuUserPoint;
import com.ruoyi.system.service.IAvuUserPointService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户积分账号Controller
 *
 * @author ruoyi
 * @date 2025-08-02
 */
@RestController
@RequestMapping("/ai/point")
public class AvuUserPointController extends BaseController
{
    @Autowired
    private IAvuUserPointService avuUserPointService;

    @Autowired
    private IAvuCustomerService avuCustomerService;

    /**
     * 查询用户积分账号列表
     */
    @PreAuthorize("@ss.hasPermi('ai:point:list')")
    @GetMapping("/list")
    public TableDataInfo list(AvuUserPoint avuUserPoint)
    {
        startPage();
        List<AvuUserPoint> list = avuUserPointService.selectAvuUserPointList(avuUserPoint);
        return getDataTable(list);
    }

    /**
     * 导出用户积分账号列表
     */
    @PreAuthorize("@ss.hasPermi('ai:point:export')")
    @Log(title = "用户积分账号", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AvuUserPoint avuUserPoint)
    {
        List<AvuUserPoint> list = avuUserPointService.selectAvuUserPointList(avuUserPoint);
        ExcelUtil<AvuUserPoint> util = new ExcelUtil<AvuUserPoint>(AvuUserPoint.class);
        //util.exportExcel(response, list, "用户积分账号数据");
        util.exportExcel(response, list, "User Point Account Data");
    }

    /**
     * 获取用户积分账号详细信息
     */
    @PreAuthorize("@ss.hasPermi('ai:point:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(avuUserPointService.selectAvuUserPointById(id));
    }

    /**
     * 新增用户积分账号
     */
    @PreAuthorize("@ss.hasPermi('ai:point:add')")
    @Log(title = "用户积分账号", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AvuUserPoint avuUserPoint)
    {
        return toAjax(avuUserPointService.insertAvuUserPoint(avuUserPoint));
    }

    /**
     * 修改用户积分账号
     */
    @PreAuthorize("@ss.hasPermi('ai:point:edit')")
    @Log(title = "用户积分账号", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AvuUserPoint avuUserPoint) throws InterruptedException {
        return toAjax(avuUserPointService.updateAvuUserPoint(avuUserPoint));
    }

    /**
     * 删除用户积分账号
     */
    @PreAuthorize("@ss.hasPermi('ai:point:remove')")
    @Log(title = "用户积分账号", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(avuUserPointService.deleteAvuUserPointByIds(ids));
    }

    /**
     * 重置token
     */
    @Log(title = "重置token", businessType = BusinessType.UPDATE)
    @PostMapping("/resetToken")
    public AjaxResult resetToken(@RequestBody AvuUserPoint avuUserPoint) throws InterruptedException {
        return success(avuUserPointService.resetToken(avuUserPoint));
    }


    /**
     * 获取用户积分账号详细信息
     */
    @PreAuthorize("@ss.hasPermi('ai:point:query')")
    @GetMapping(value = "/getPanelGroupInfo/{id}")
    public AjaxResult getPanelGroupInfo(@PathVariable("id") Long id)
    {
        return success(avuCustomerService.selectAvuUserPanelGroupInfoById(id));
    }

}
