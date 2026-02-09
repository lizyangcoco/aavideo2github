package com.ruoyi.util;

import com.ruoyi.ai.data.dto.*;
import com.ruoyi.ai.data.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * @author lizyang
 * @date 2025-07-31
 */

@Component
@Slf4j
public class RequestUtil {


    //  API 的基础 URL
    private final String baseUrl = "https://api.vidu.com/ent/v2/";
    private final String apiKayForeign = "vda_818290931961708544_hZ64hDEGAvYVr6Cw5kbscZBURrNZJYia";
//    private final String apiKayIn = "vda_2676192109462380_tzozT3kGWakDSn0yzvwklJst0qt6AEC8";

    /**
     * 公共 POST 请求方法
     */
    private <T> T postForObject(String url, HttpHeaders headers, Object requestBody, Class<T> responseType) {
        HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);
        return new RestTemplate().postForObject(url, entity, responseType);
    }

    /**
     * 公共 GET 请求方法
     */
    private <T> T getForObject(String url, HttpHeaders headers, Class<T> responseType) {
        HttpEntity<Object> entity = new HttpEntity<>(headers);
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.exchange(url, HttpMethod.GET, entity, responseType).getBody();
    }

    /**
     * 发起 img2video 请求
     */
    public EntImg2videoVO img2video(EntImg2videoDTO img2videoDTO) {
        String url = img2videoDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", img2videoDTO.getModel());
        requestBody.put("images", img2videoDTO.getImages());
        requestBody.put("prompt", img2videoDTO.getPrompt());
        requestBody.put("duration", img2videoDTO.getDuration());
        requestBody.put("seed", img2videoDTO.getSeed());
        requestBody.put("resolution", img2videoDTO.getResolution());
        requestBody.put("movement_amplitude", img2videoDTO.getMovement_amplitude());
        requestBody.put("bgm", img2videoDTO.getBgm());
        requestBody.put("payload", img2videoDTO.getPayload());
        requestBody.put("off_peak", img2videoDTO.getOff_peak());
        requestBody.put("callback_url", img2videoDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntImg2videoVO.class);
    }
    /**
     * 发起 img2videoQ3 请求 - 图生视频Q3版本
     */
    public EntImg2videoQ3VO img2videoQ3(EntImg2videoQ3DTO img2videoQ3DTO) {
        String url = img2videoQ3DTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", img2videoQ3DTO.getModel());
        requestBody.put("images", img2videoQ3DTO.getImages());
        requestBody.put("prompt", img2videoQ3DTO.getPrompt());
        requestBody.put("duration", img2videoQ3DTO.getDuration());
        requestBody.put("seed", img2videoQ3DTO.getSeed());
        requestBody.put("resolution", img2videoQ3DTO.getResolution());
        requestBody.put("movement_amplitude", img2videoQ3DTO.getMovement_amplitude());
        requestBody.put("bgm", img2videoQ3DTO.getBgm());
        requestBody.put("audio", img2videoQ3DTO.getAudio());          // 新增
        requestBody.put("payload", img2videoQ3DTO.getPayload());
        requestBody.put("off_peak", img2videoQ3DTO.getOff_peak());
        requestBody.put("watermark", img2videoQ3DTO.getWatermark());  // 新增
        requestBody.put("wm_position", img2videoQ3DTO.getWm_position()); // 新增
        requestBody.put("wm_url", img2videoQ3DTO.getWm_url());       // 新增
        requestBody.put("meta_data", img2videoQ3DTO.getMeta_data()); // 新增
        requestBody.put("callback_url", img2videoQ3DTO.getCallback_url());

        log.info("requestBody:{}", requestBody);
        return postForObject(url, headers, requestBody, EntImg2videoQ3VO.class);
    }


    /**
     * 发起 ref2video 请求
     */
    public EntRef2videoVO ref2video(EntRef2videoDTO ref2videoDTO) {
        String url = ref2videoDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", ref2videoDTO.getModel());
        requestBody.put("images", ref2videoDTO.getImages());
        requestBody.put("prompt", ref2videoDTO.getPrompt());
        requestBody.put("duration", ref2videoDTO.getDuration());
        requestBody.put("seed", ref2videoDTO.getSeed());
        requestBody.put("aspect_ratio", ref2videoDTO.getAspect_ratio());
        requestBody.put("resolution", ref2videoDTO.getResolution());
        requestBody.put("movement_amplitude", ref2videoDTO.getMovement_amplitude());
        requestBody.put("bgm", ref2videoDTO.getBgm());
        requestBody.put("payload", ref2videoDTO.getPayload());
        requestBody.put("off_peak", ref2videoDTO.getOff_peak());
        requestBody.put("callback_url", ref2videoDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntRef2videoVO.class);
    }

    /**
     * 发起 startEnd2Video 请求
     */
    public EntStartEnd2VideoVO startEnd2Video(EntStartEnd2VideoDTO startEnd2VideoDTO) {
        String url = startEnd2VideoDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", startEnd2VideoDTO.getModel());
        requestBody.put("images", startEnd2VideoDTO.getImages());
        requestBody.put("prompt", startEnd2VideoDTO.getPrompt());
        requestBody.put("duration", startEnd2VideoDTO.getDuration());
        requestBody.put("seed", startEnd2VideoDTO.getSeed());
        requestBody.put("resolution", startEnd2VideoDTO.getResolution());
        requestBody.put("movement_amplitude", startEnd2VideoDTO.getMovement_amplitude());
        requestBody.put("bgm", startEnd2VideoDTO.getBgm());
        requestBody.put("payload", startEnd2VideoDTO.getPayload());
        requestBody.put("off_peak", startEnd2VideoDTO.getOff_peak());
        requestBody.put("callback_url", startEnd2VideoDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntStartEnd2VideoVO.class);
    }

    /**
     * 发起 text2Video 请求
     */
    public EntText2VideoVO text2Video(EntText2VideoDTO text2VideoDTO) {
        String url = text2VideoDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", text2VideoDTO.getModel());
        requestBody.put("style", text2VideoDTO.getStyle());
        requestBody.put("prompt", text2VideoDTO.getPrompt());
        requestBody.put("duration", text2VideoDTO.getDuration());
        requestBody.put("seed", text2VideoDTO.getSeed());
        requestBody.put("aspect_ratio", text2VideoDTO.getAspect_ratio());
        requestBody.put("resolution", text2VideoDTO.getResolution());
        requestBody.put("movement_amplitude", text2VideoDTO.getMovement_amplitude());
        requestBody.put("bgm", text2VideoDTO.getBgm());
        requestBody.put("payload", text2VideoDTO.getPayload());
        requestBody.put("off_peak", text2VideoDTO.getOff_peak());
        requestBody.put("callback_url", text2VideoDTO.getCallback_url());

        log.info("requestBody:{}",requestBody);
        return postForObject(url, headers, requestBody, EntText2VideoVO.class);
    }
    /**
     * 发起 text2VideoQ3 请求 - 文生视频Q3版本
     */
    public EntText2VideoQ3VO text2VideoQ3(EntText2VideoQ3DTO text2VideoQ3DTO) {
        String url = text2VideoQ3DTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", text2VideoQ3DTO.getModel());
        requestBody.put("style", text2VideoQ3DTO.getStyle());
        requestBody.put("prompt", text2VideoQ3DTO.getPrompt());
        requestBody.put("duration", text2VideoQ3DTO.getDuration());
        requestBody.put("seed", text2VideoQ3DTO.getSeed());
        requestBody.put("aspect_ratio", text2VideoQ3DTO.getAspect_ratio());
        requestBody.put("resolution", text2VideoQ3DTO.getResolution());
        requestBody.put("movement_amplitude", text2VideoQ3DTO.getMovement_amplitude());
        requestBody.put("bgm", text2VideoQ3DTO.getBgm());
        requestBody.put("audio", text2VideoQ3DTO.getAudio());          // 新增
        requestBody.put("payload", text2VideoQ3DTO.getPayload());
        requestBody.put("off_peak", text2VideoQ3DTO.getOff_peak());
        requestBody.put("watermark", text2VideoQ3DTO.getWatermark());  // 新增
        requestBody.put("wm_position", text2VideoQ3DTO.getWm_position()); // 新增
        requestBody.put("wm_url", text2VideoQ3DTO.getWm_url());       // 新增
        requestBody.put("meta_data", text2VideoQ3DTO.getMeta_data()); // 新增
        requestBody.put("callback_url", text2VideoQ3DTO.getCallback_url());

        log.info("requestBody:{}", requestBody);
        return postForObject(url, headers, requestBody, EntText2VideoQ3VO.class);
    }


    /**
     * 查询任务创建结果
     *
     * @param taskId 任务ID
     * @return 任务创建结果
     */
    public TaskCreationsVO getTaskCreations(String taskId) {
        String url = baseUrl + "tasks/" + taskId + "/creations";

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        return getForObject(url, headers, TaskCreationsVO.class);
    }

    /**
     * 取消任务
     *
     * @param taskId 任务ID
     * @return 取消结果
     */
    public TaskCancelVO cancelTask(String taskId) {
        String url = baseUrl + "tasks/" + taskId + "/cancel";

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", taskId);

        return postForObject(url, headers, requestBody, TaskCancelVO.class);
    }

    /**
     * 查询积分
     *
     * @param showDetail 是否展示全部生效中的资源包详情
     * @return 积分信息
     */
    public CreditsVO getCredits(boolean showDetail) {
        String url = baseUrl + "credits?show_detail=" + showDetail;

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        return getForObject(url, headers, CreditsVO.class);
    }

    /**
     * 推荐提示词
     *
     * @param promptRecommendationDTO 推荐提示词请求参数
     * @return 推荐提示词结果
     */
    public PromptRecommendationVO recommendPrompts(PromptRecommendationDTO promptRecommendationDTO) {
        String url = baseUrl + "img2video-prompt-recommendation";

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        return postForObject(url, headers, promptRecommendationDTO, PromptRecommendationVO.class);
    }



    /**
     * 发起 template2Video 请求
     */
    public EntTemplate2VideoVO template2Video(EntTemplate2VideoDTO template2VideoDTO) {
        String url = template2VideoDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("template", template2VideoDTO.getTemplate());
        requestBody.put("images", template2VideoDTO.getImages());
        requestBody.put("prompt", template2VideoDTO.getPrompt());
        requestBody.put("seed", template2VideoDTO.getSeed());
        requestBody.put("aspect_ratio", template2VideoDTO.getAspect_ratio());
        requestBody.put("area", template2VideoDTO.getArea());
        requestBody.put("beast", template2VideoDTO.getBeast());
        requestBody.put("bgm", template2VideoDTO.getBgm());
        requestBody.put("payload", template2VideoDTO.getPayload());
        requestBody.put("callback_url", template2VideoDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntTemplate2VideoVO.class);
    }

    /**
     * 发起 templateStory 请求
     */
    public EntTemplateStoryVO templateStory(EntTemplateStoryDTO templateStoryDTO) {
        String url = baseUrl + "template-story";

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("story", templateStoryDTO.getStory());
        requestBody.put("images", templateStoryDTO.getImages());
        requestBody.put("payload", templateStoryDTO.getPayload());
        requestBody.put("callback_url", templateStoryDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntTemplateStoryVO.class);
    }

    /**
     * 发起 upscaleNew 请求
     */
    public UpscaleNewVO upscaleNew(UpscaleNewDTO upscaleNewDTO) {
        String url = baseUrl + "upscale-new";

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("video_url", upscaleNewDTO.getVideo_url());
        requestBody.put("video_creation_id", upscaleNewDTO.getVideo_creation_id());
        requestBody.put("upscale_resolution", upscaleNewDTO.getUpscale_resolution());
        requestBody.put("payload", upscaleNewDTO.getPayload());
        requestBody.put("callback_url", upscaleNewDTO.getCallback_url());

        return postForObject(url, headers, requestBody, UpscaleNewVO.class);
    }

    /**
     * 发起 lipSync 请求
     */
    public EntLipSyncVO lipSync(EntLipSyncDTO lipSyncDTO) {
        String url = lipSyncDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("video_url", lipSyncDTO.getVideo_url());
        requestBody.put("audio_url", lipSyncDTO.getAudio_url());
        requestBody.put("text", lipSyncDTO.getText());
        requestBody.put("speed", lipSyncDTO.getSpeed());
        requestBody.put("character_id", lipSyncDTO.getCharacter_id());
        requestBody.put("volume", lipSyncDTO.getVolume());
        requestBody.put("language", lipSyncDTO.getLanguage());
        requestBody.put("callback_url", lipSyncDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntLipSyncVO.class);
    }

    /**
     * 发起 text2Audio 请求
     */
    public EntText2AudioVO text2Audio(EntText2AudioDTO text2AudioDTO) {
        String url = text2AudioDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", text2AudioDTO.getModel());
        requestBody.put("prompt", text2AudioDTO.getPrompt());
        requestBody.put("duration", text2AudioDTO.getDuration());
        requestBody.put("seed", text2AudioDTO.getSeed());
        requestBody.put("callback_url", text2AudioDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntText2AudioVO.class);
    }

    /**
     * 发起 timing2Audio 请求
     */
    public EntTiming2AudioVO timing2Audio(EntTiming2AudioDTO timing2AudioDTO) {
        String url = timing2AudioDTO.getAvuReqConfig().getAvRoute();

        // 构造请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Token " + apiKayForeign);

        // 构造请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", timing2AudioDTO.getModel());
        requestBody.put("duration", timing2AudioDTO.getDuration());
        requestBody.put("timing_prompts", timing2AudioDTO.getTiming_prompts());
        requestBody.put("seed", timing2AudioDTO.getSeed());
        requestBody.put("callback_url", timing2AudioDTO.getCallback_url());

        return postForObject(url, headers, requestBody, EntTiming2AudioVO.class);
    }

}
