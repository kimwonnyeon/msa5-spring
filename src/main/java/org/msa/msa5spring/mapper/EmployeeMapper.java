package org.msa.msa5spring.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.msa.msa5spring.entity.Employee;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> pagination(@Param("offset") Integer offset, @Param("limit") Integer limit);
    Employee findByPk(@Param("empId") Long id);
}
