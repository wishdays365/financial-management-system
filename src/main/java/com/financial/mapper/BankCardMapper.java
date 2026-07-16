package com.financial.mapper;

import com.financial.entity.BankCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BankCardMapper {
    List<BankCard> findByCustomerId(Integer customerId);
    BankCard findByCardId(String cardId);
    int insert(BankCard bankCard);
    int deleteByCustomerId(@Param("customerId") Integer customerId);
}
