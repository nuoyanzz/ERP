package com.erp.pa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.pa.domain.entity.PaInstock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface PaInstockMapper extends BaseMapper<PaInstock> {

    /**
     * 条件更新：仅当单据仍为暂存状态时才标记为已审核。
     * <p>
     * 返回受影响行数：1 = 抢占成功，0 = 已被他人审核或状态已变。
     * 这是防止并发重复过账的关键——read-then-update 无法防止两个事务
     * 同时读到 DRAFT 然后各自执行一遍。
     */
    @Update("UPDATE pa_instock SET status = #{toStatus}, " +
            "audit_by = #{auditBy}, audit_time = #{auditTime}, " +
            "voucher_status = #{voucherStatus}, voucher_id = #{voucherId}, " +
            "total_amount = #{totalAmount}, total_cost = #{totalCost}, tax_amount = #{taxAmount}, " +
            "update_time = NOW() " +
            "WHERE id = #{id} AND status = #{fromStatus}")
    int markAuditedIfStatus(@Param("id") Long id,
                            @Param("fromStatus") Integer fromStatus,
                            @Param("toStatus") Integer toStatus,
                            @Param("auditBy") Long auditBy,
                            @Param("auditTime") LocalDateTime auditTime,
                            @Param("voucherStatus") Integer voucherStatus,
                            @Param("voucherId") Long voucherId,
                            @Param("totalAmount") java.math.BigDecimal totalAmount,
                            @Param("totalCost") java.math.BigDecimal totalCost,
                            @Param("taxAmount") java.math.BigDecimal taxAmount);
}