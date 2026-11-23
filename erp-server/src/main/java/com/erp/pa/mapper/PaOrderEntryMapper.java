package com.erp.pa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.pa.domain.entity.PaOrderEntry;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface PaOrderEntryMapper extends BaseMapper<PaOrderEntry> {

    /**
     * 原子增加已入库数量，并做条件校验防止超收。
     * <p>
     * WHERE 子句确保 {@code received_qty + qty <= qty}（即不超收）。
     * 返回 0 表示超收，调用方应中止并提示。
     */
    @Update("""
            UPDATE pa_order_entry SET received_qty = received_qty + #{qty}
            WHERE id = #{id} AND received_qty + #{qty} <= qty
            """)
    int addReceivedQty(@Param("id") Long id, @Param("qty") java.math.BigDecimal qty);
}








