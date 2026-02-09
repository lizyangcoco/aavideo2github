package com.ruoyi.ai.service;

import com.ruoyi.ai.data.dto.EntText2AudioDTO;
import com.ruoyi.ai.data.dto.EntTiming2AudioDTO;
import com.ruoyi.ai.data.vo.EntText2AudioVO;
import com.ruoyi.ai.data.vo.EntTiming2AudioVO;

/**
 * @author lizyang
 * @date 2025-08-15
 */
public interface AudApiService {



    /**
     * 文生音频接口
     *
     * @param text2AudioDTO 文生音频请求参数
     * @return 文生音频响应结果
     */
    EntText2AudioVO processText2Audio(EntText2AudioDTO text2AudioDTO);

    /**
     * 可控文生音效接口
     *
     * @param timing2AudioDTO 可控文生音效请求参数
     * @return 可控文生音效响应结果
     */
    EntTiming2AudioVO processTiming2Audio(EntTiming2AudioDTO timing2AudioDTO);
}
