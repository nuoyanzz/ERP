package com.erp.sa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.erp.sa.domain.entity.SaOrderEntry;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface SaOrderEntryMapper extends BaseMapper<SaOrderEntry> {

    /**
     * 原子增加已出库数量，并做条件校验防止超发。
     * <p>
     * WHERE 子句确保 {@code delivered_qty + qty <= qty}（即不超发）。
     * 返回 0 表示超发，调用方应中止并提示。
     */
    @Update("""
            UPDATE sa_order_entry SET delivered_qty = delivered_qty + #{qty}
            WHERE id = #{id} AND delivered_qty + #{qty} <= qty
            """)
    int addDeliveredQty(@Param("id") Long id, @Param("qty") java.math.BigDecimal qty);
}








