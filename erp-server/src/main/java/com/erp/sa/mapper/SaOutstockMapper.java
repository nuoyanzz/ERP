package com.erp.sa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.sa.domain.entity.SaOutstock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface SaOutstockMapper extends BaseMapper<SaOutstock> {

    /**
     * 条件更新：仅当单据仍为暂存状态时才标记为已审核。
     * <p>
     * 返回受影响行数：1 = 抢占成功，0 = 已被他人审核或状态已变。
     */
    @Update("UPDATE sa_outstock SET status = #{toStatus}, " +
            "audit_by = #{auditBy}, audit_time = #{auditTime}, " +
            "voucher_status = #{voucherStatus}, voucher_id = #{voucherId}, " +
            "total_cost = #{totalCost}, total_amount = #{totalAmount}, " +
            "net_amount = #{netAmount}, tax_amount = #{taxAmount}, " +
            "update_time = NOW() " +
            "WHERE id = #{id} AND status = #{fromStatus}")
    int markAuditedIfStatus(@Param("id") Long id,
                            @Param("fromStatus") Integer fromStatus,
                            @Param("toStatus") Integer toStatus,
                            @Param("auditBy") Long auditBy,
                            @Param("auditTime") LocalDateTime auditTime,
                            @Param("voucherStatus") Integer voucherStatus,
                            @Param("voucherId") Long voucherId,
                            @Param("totalCost") java.math.BigDecimal totalCost,
                            @Param("totalAmount") java.math.BigDecimal totalAmount,
                            @Param("netAmount") java.math.BigDecimal netAmount,
                            @Param("taxAmount") java.math.BigDecimal taxAmount);
}