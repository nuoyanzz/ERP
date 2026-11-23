package com.erp.ic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.ic.domain.entity.IcTransfer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface IcTransferMapper extends BaseMapper<IcTransfer> {

    /**
     * 条件更新：仅当单据仍为暂存状态时才标记为已审核。
     * <p>
     * 返回受影响行数：1 = 抢占成功，0 = 已被他人审核或状态已变。
     */
    @Update("UPDATE ic_transfer SET status = #{toStatus}, " +
            "audit_by = #{auditBy}, audit_time = #{auditTime}, " +
            "update_time = NOW() " +
            "WHERE id = #{id} AND status = #{fromStatus}")
    int markAuditedIfStatus(@Param("id") Long id,
                            @Param("fromStatus") Integer fromStatus,
                            @Param("toStatus") Integer toStatus,
                            @Param("auditBy") Long auditBy,
                            @Param("auditTime") LocalDateTime auditTime);
}