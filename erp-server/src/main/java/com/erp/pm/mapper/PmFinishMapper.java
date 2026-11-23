package com.erp.pm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.pm.domain.entity.PmFinish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Mapper
public interface PmFinishMapper extends BaseMapper<PmFinish> {

    /**
     * 条件更新：仅当单据仍为暂存状态时才标记为已审核。
     * <p>
     * 返回受影响行数：1 = 抢占成功，0 = 已被他人审核或状态已变。
     */
    @Update("UPDATE pm_finish SET status = #{toStatus}, " +
            "cost_amount = #{costAmount}, material_cost = #{materialCost}, " +
            "labor_cost = #{laborCost}, overhead_cost = #{overheadCost}, " +
            "unit_cost = #{unitCost}, voucher_id = #{voucherId}, " +
            "cost_voucher_id = #{costVoucherId}, " +
            "audit_by = #{auditBy}, audit_time = #{auditTime}, " +
            "update_time = NOW() " +
            "WHERE id = #{id} AND status = #{fromStatus}")
    int markAuditedIfStatus(@Param("id") Long id,
                            @Param("fromStatus") Integer fromStatus,
                            @Param("toStatus") Integer toStatus,
                            @Param("costAmount") BigDecimal costAmount,
                            @Param("materialCost") BigDecimal materialCost,
                            @Param("laborCost") BigDecimal laborCost,
                            @Param("overheadCost") BigDecimal overheadCost,
                            @Param("unitCost") BigDecimal unitCost,
                            @Param("voucherId") Long voucherId,
                            @Param("costVoucherId") Long costVoucherId,
                            @Param("auditBy") Long auditBy,
                            @Param("auditTime") LocalDateTime auditTime);
}