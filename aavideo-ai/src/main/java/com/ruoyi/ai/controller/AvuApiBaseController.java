package com.ruoyi.ai.controller;

import com.ruoyi.ai.data.dto.PromptRecommendationDTO;
import com.ruoyi.ai.data.vo.CreditsVO;
import com.ruoyi.ai.data.vo.PromptRecommendationVO;
import com.ruoyi.ai.data.vo.TaskCancelVO;
import com.ruoyi.ai.data.vo.TaskCreationsVO;
import com.ruoyi.ai.service.AvuApiBaseService;
import com.ruoyi.common.core.domain.AjaxResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@RestController
@RequestMapping("/ent/base")
@Slf4j
public class AvuApiBaseController extends BaseController {

    @Autowired
    private AvuApiBaseService avuApiBaseService;


    /**
     * 查询积分
     * GET <a href="https://api.vidu.cn/ent/v2/credits">...</a>
     * 对内查询接口，不对外公开
     */
    @GetMapping("/credits")
    public AjaxResult getCredits(@RequestParam(defaultValue = "false") boolean showDetail) {
        CreditsVO creditsVO = avuApiBaseService.getCredits(showDetail);
        return AjaxResult.successEn(creditsVO);
    }

}
