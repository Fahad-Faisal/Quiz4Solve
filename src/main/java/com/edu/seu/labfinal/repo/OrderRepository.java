package com.edu.seu.labfinal.repo;

import com.edu.seu.labfinal.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order,String> {
    @Query("SELECT COUNT(o) FROM Order o WHERE DATE(o.dateTime) = CURRENT_DATE")
    Long countOrdersToday();

    @Query("SELECT COALESCE(SUM(o.total), 0) FROM Order o WHERE YEAR(o.dateTime) = YEAR(CURRENT_DATE) AND MONTH(o.dateTime) = MONTH(CURRENT_DATE)")
    Integer getThisMonthsRevenue();
}
