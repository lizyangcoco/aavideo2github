package com.ruoyi.ai.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.ruoyi.ai.domain.AvuCustomer;
import com.ruoyi.ai.service.IAvuCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户用户Controller
 *
 * @author ruoyi
 * @date 2025-07-31
 */
@RestController
@RequestMapping("/ai/customer")
public class AvuCustomerController extends BaseController
{
    @Autowired
    private IAvuCustomerService avuCustomerService;

    /**
     * 查询客户用户列表
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(AvuCustomer avuCustomer)
    {
        startPage();
        List<AvuCustomer> list = avuCustomerService.selectAvuCustomerList(avuCustomer);
        return getDataTable(list);
    }

    /**
     * 导出客户用户列表
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:export')")
    @Log(title = "客户用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AvuCustomer avuCustomer)
    {
        List<AvuCustomer> list = avuCustomerService.selectAvuCustomerList(avuCustomer);
        ExcelUtil<AvuCustomer> util = new ExcelUtil<AvuCustomer>(AvuCustomer.class);
        //util.exportExcel(response, list, "客户用户数据");
        util.exportExcel(response, list, "Customer User Data");
    }

    /**
     * 获取客户用户详细信息
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(avuCustomerService.selectAvuCustomerById(id));
    }

    /**
     * 新增客户用户
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:add')")
    @Log(title = "客户用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AvuCustomer avuCustomer)
    {
        return toAjaxEn(avuCustomerService.insertAvuCustomer(avuCustomer));
    }

    /**
     * 修改客户用户
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:edit')")
    @Log(title = "客户用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AvuCustomer avuCustomer)
    {
        return toAjaxEn(avuCustomerService.updateAvuCustomer(avuCustomer));
    }

    /**
     * 删除客户用户
     */
    @PreAuthorize("@ss.hasPermi('ai:customer:remove')")
    @Log(title = "客户用户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjaxEn(avuCustomerService.deleteAvuCustomerByIds(ids));
    }



}
