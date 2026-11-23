package com.erp.ar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.ar.domain.entity.ArReceivable;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

@Mapper
public interface ArReceivableMapper extends BaseMapper<ArReceivable> {

    /**
     * 原子增加已核销金额，并做条件校验防止超核销。
     * <p>
     * WHERE 子句确保 {@code received_amount + amount <= amount}（即不超核销）。
     * 返回 0 表示超核销，调用方应中止并提示。
     */
    @Update("""
            UPDATE ar_receivable SET received_amount = received_amount + #{amount}
            WHERE id = #{id} AND received_amount + #{amount} <= amount
            """)
    int addReceivedAmount(@Param("id") Long id, @Param("amount") BigDecimal amount);
}