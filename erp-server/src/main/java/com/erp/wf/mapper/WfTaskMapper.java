package com.erp.wf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.wf.domain.entity.WfTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface WfTaskMapper extends BaseMapper<WfTask> {

    /**
     * 条件更新任务状态：仅当任务仍为 PENDING 时才更新。
     * <p>
     * 返回 1 = 抢占成功，0 = 任务已被他人处理或状态已变。
     * 防止并发审批同一任务时重复推进流程。
     */
    @Update("UPDATE wf_task SET status = #{toStatus}, " +
            "comment = #{comment}, operate_by = #{operateBy}, operate_time = #{operateTime} " +
            "WHERE id = #{id} AND status = #{fromStatus}")
    int markTaskIfPending(@Param("id") Long id,
                          @Param("fromStatus") Integer fromStatus,
                          @Param("toStatus") Integer toStatus,
                          @Param("comment") String comment,
                          @Param("operateBy") Long operateBy,
                          @Param("operateTime") LocalDateTime operateTime);
}