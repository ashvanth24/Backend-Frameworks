package com.examly.springapp.repository;

import com.examly.springapp.model.MembershipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {
    @Query("SELECT mt FROM MembershipType mt WHERE mt.typeName = :name")
    List<MembershipType> findByTypeName(@Param("name") String name);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.price BETWEEN :min AND :max")
    List<MembershipType> findByPriceBetween(@Param("min") Double min, @Param("max") Double max);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.durationInMonths > :months")
    List<MembershipType> findByDurationInMonthsGreaterThan(@Param("months") Integer months);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.price < :price")
    List<MembershipType> findByPriceLessThan(@Param("price") Double price);
}
