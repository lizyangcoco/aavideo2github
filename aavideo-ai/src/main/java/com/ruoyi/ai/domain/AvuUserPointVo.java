package com.ruoyi.ai.domain;

import com.ruoyi.system.domain.AvuUserPoint;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

@Data
public class AvuUserPointVo extends AvuUserPoint {

    private BigDecimal pointTotal;

    private BigInteger total;

    private BigInteger taskTotal;
}
