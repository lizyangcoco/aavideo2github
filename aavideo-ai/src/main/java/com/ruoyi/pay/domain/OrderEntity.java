package com.ruoyi.pay.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.enums.UserStatus;
import com.ruoyi.pay.constant.CodeConstants;
import com.ruoyi.pay.data.en.OrderStatusEnum;
import com.ruoyi.pay.data.en.PayStatusEnum;
import com.ruoyi.util.SnowFlake;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单对象 perf_order
 *
 * @author ruoyi
 * @date 2024-03-06
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ApiModelProperty(value = "订单id")
    private Long id;

    /**
     * 订单编号
     */
    @ApiModelProperty(value = "订单编号")
    @Excel(name = "订单编号")
    private String sn;

    /**
     * 会员ID
     */
    @ApiModelProperty(value = "会员ID")
    @Excel(name = "会员ID")
    private String memberId;

    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户名")
    @Excel(name = "用户名")
    private String memberName;

    /**
     * 订单状态（字典 order_status_code）
     */
    @ApiModelProperty(value = "订单状态_code")
    @Excel(name = "订单状态", readConverterExp = "字=典,o=rder_status_code")
    private String orderStatus;

    /**
     * 付款状态（字典 pay_status_code）
     */
    @ApiModelProperty(value = "付款状态_code")
    @Excel(name = "付款状态", readConverterExp = "字=典,p=ay_status_code")
    private String payStatus;

    /**
     * 货运状态（字典 deliver_status_code）
     */
    @ApiModelProperty(value = "货运状态_code")
    @Excel(name = "货运状态", readConverterExp = "字=典,d=eliver_status_code")
    private String deliverStatus;

    /**
     * 第三方付款流水号
     */
    @ApiModelProperty(value = "第三方付款流水号")
    @Excel(name = "第三方付款流水号")
    private String transactionId;

    /**
     * 支付方式（字典 payment_method_code）
     */
    @ApiModelProperty(value = "支付方式_code")
    @Excel(name = "支付方式", readConverterExp = "字=典,p=ayment_method_code")
    private String paymentMethod;

    /**
     * 支付时间
     */
    @ApiModelProperty(value = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentTime;

    /**
     * 收件人姓名
     */
    @ApiModelProperty(value = "收件人姓名")
    @Excel(name = "收件人姓名")
    private String consigneeName;

    /**
     * 收件人手机
     */
    @ApiModelProperty(value = "收件人手机")
    @Excel(name = "收件人手机")
    private String consigneeMobile;

    /**
     * 配送方式（字典 delivery_method_code）
     */
    @ApiModelProperty(value = "配送方式_code")
    @Excel(name = "配送方式", readConverterExp = "字=典,d=elivery_method_code")
    private String deliveryMethod;

    /**
     * 地址名称（用","分割）
     */
    @ApiModelProperty(value = "地址名称")
    @Excel(name = "地址名称", readConverterExp = "用,分割")
    private String consigneeAddressPath;

    /**
     * 地址id（用","分割）
     */
    @ApiModelProperty(value = "地址id")
    @Excel(name = "地址id", readConverterExp = "用,分割")
    private String consigneeAddressIdPath;

    /**
     * 详细地址
     */
    @ApiModelProperty(value = "详细地址")
    @Excel(name = "详细地址")
    private String consigneeDetail;

    /**
     * 总价格
     */
    @ApiModelProperty(value = "总价格")
    @Excel(name = "总价格")
    private BigDecimal totalAmount;

    /**
     * 最终付款金额
     */
    @ApiModelProperty(value = "最终付款金额")
    @Excel(name = "最终付款金额")
    private BigDecimal billPrice;

    /**
     * 商品价格
     */
    @ApiModelProperty(value = "商品价格")
    @Excel(name = "商品价格")
    private BigDecimal goodsPrice;

    /**
     * 运费
     */
    @ApiModelProperty(value = "运费")
    @Excel(name = "运费")
    private BigDecimal freightPrice;

    /**
     * 优惠码id
     */
    @ApiModelProperty(value = "优惠码id")
    @Excel(name = "优惠码id")
    private Long discountId;

    /**
     * 优惠的金额
     */
    @ApiModelProperty(value = "优惠的金额")
    @Excel(name = "优惠的金额")
    private BigDecimal discountPrice;

    /**
     * 使用的优惠码
     */
    @ApiModelProperty(value = "使用的优惠码")
    @Excel(name = "使用的优惠码")
    private String discountCode;

    /**
     * 修改价格
     */
    @ApiModelProperty(value = "修改价格")
    @Excel(name = "修改价格")
    private BigDecimal updatePrice;

    /**
     * 发货单号
     */
    @ApiModelProperty(value = "发货单号")
    @Excel(name = "发货单号")
    private String logisticsNo;

    /**
     * 物流公司CODE
     */
    @ApiModelProperty(value = "物流公司CODE")
    @Excel(name = "物流公司CODE")
    private String logisticsCode;

    /**
     * 物流公司名称
     */
    @ApiModelProperty(value = "物流公司名称")
    @Excel(name = "物流公司名称")
    private String logisticsName;

    /**
     * 订单商品总重量
     */
    @ApiModelProperty(value = "订单商品总重量")
    @Excel(name = "订单商品总重量")
    private BigDecimal weight;

    @ApiModelProperty(value = "订单充值积分")
    private Integer credits;

    /**
     * 商品数量
     */
    @ApiModelProperty(value = "商品数量")
    @Excel(name = "商品数量")
    private Long goodsNum;

    @ApiModelProperty(value = "海报id")
    private Long posterId;

    /**
     * 买家订单备注
     */
    @ApiModelProperty(value = "买家订单备注")
    @Excel(name = "买家订单备注")
    private String buyerRemark;

    /**
     * 订单取消原因
     */
    @ApiModelProperty(value = "订单取消原因")
    @Excel(name = "订单取消原因")
    private String cancelReason;

    /**
     * 完成时间
     */
    @ApiModelProperty(value = "完成时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date completeTime;

    /**
     * 送货时间
     */
    @ApiModelProperty(value = "送货时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "送货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date logisticsTime;

    /**
     * 支付方式返回的交易号
     */
    @ApiModelProperty(value = "支付方式返回的交易号")
    @Excel(name = "支付方式返回的交易号")
    private String payOrderNo;

    /**
     * 是否需要发票
     */
    @ApiModelProperty(value = "是否需要发票")
    @Excel(name = "是否需要发票")
    private Integer needReceipt;

    /**
     * 订单类型（字典 OrderTypeEnum）
     */
    @ApiModelProperty(value = "订单类型_code")
    @Excel(name = "订单类型", readConverterExp = "字=典,O=rderTypeEnum")
    private String orderType;

    /**
     * 订单促销类型
     */
    @ApiModelProperty(value = "订单促销类型")
    @Excel(name = "订单促销类型")
    private String orderPromotionType;

    /**
     * 价格详情
     */
    @ApiModelProperty(value = "价格详情")
    @Excel(name = "价格详情")
    private String priceDetail;

    /**
     * 订单是否支持原路退回
     */
    @ApiModelProperty(value = "订单是否支持原路退回")
    @Excel(name = "订单是否支持原路退回")
    private Integer canReturn;

    /**
     * 提货码
     */
    @ApiModelProperty(value = "提货码")
    @Excel(name = "提货码")
    private String verificationCode;

    /**
     * 二维码（实物为提货码，虚拟货物为账号）
     */
    @ApiModelProperty(value = "二维码（实物为提货码，虚拟货物为账号）")
    @Excel(name = "二维码", readConverterExp = "实=物为提货码，虚拟货物为账号")
    private String qrCode;

    /**
     * 自提点地址
     */
    @ApiModelProperty(value = "自提点地址")
    @Excel(name = "自提点地址")
    private String storeAddressPath;

    /**
     * 自提点电话
     */
    @ApiModelProperty(value = "自提点电话")
    @Excel(name = "自提点电话")
    private String storeAddressMobile;

    /**
     * 自提点地址经纬度
     */
    @ApiModelProperty(value = "自提点地址经纬度")
    @Excel(name = "自提点地址经纬度")
    private String storeAddressCenter;

    /**
     * 删除标志 0 未删除;2 已删除
     */
    @ApiModelProperty(value = "删除标志 0 未删除;2 已删除")
    private String delFlag;

    /** 支付ID */
    private String paymentId;

    /** 支付状态 */
    private String paymentStatus;

    /** 实际支付金额 */
    private BigDecimal actualAmount;

    /** 货币类型 */
    private String currency;


    public OrderEntity(LoginUser user, BigDecimal price) {
        Date nowDate = new Date();
        this.setSn(SnowFlake.createStr(CodeConstants.ORDER_SN_PREFIX));
        if (null != user) {
            this.setMemberId(String.valueOf(user.getUserId()));
            this.setMemberName(user.getUsername());
        }
        this.setBillPrice(BigDecimal.ZERO);
        this.setTotalAmount(BigDecimal.ZERO);
        this.setGoodsNum(1L);

        //设置默认的支付状态和订单状态
        this.setOrderStatus(OrderStatusEnum.UNDELIVERED.getCode().toString());
        this.setPayStatus(PayStatusEnum.UNPAID.getCode().toString());
        this.setDelFlag(UserStatus.OK.getCode());
        this.setCreateTime(nowDate);
        this.setUpdateTime(nowDate);
    }
}

