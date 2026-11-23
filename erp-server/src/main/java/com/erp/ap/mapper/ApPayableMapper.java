package com.erp.ap.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.ap.domain.entity.ApPayable;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

@Mapper
public interface ApPayableMapper extends BaseMapper<ApPayable> {

    /**
     * 原子增加已核销金额，并做条件校验防止超核销。
     * <p>
     * WHERE 子句确保 {@code paid_amount + amount <= amount}（即不超核销）。
     * 返回 0 表示超核销，调用方应中止并提示。
     */
    @Update("""
            UPDATE ap_payable SET paid_amount = paid_amount + #{amount}
            WHERE id = #{id} AND paid_amount + #{amount} <= amount
            """)
    int addPaidAmount(@Param("id") Long id, @Param("amount") BigDecimal amount);
}