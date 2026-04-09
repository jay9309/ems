package jayemployee.ems.backend.service;

import jayemployee.ems.backend.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
	EmployeeDto createEmployee(EmployeeDto employeeDto);

    // ✅ GET BY ID
    EmployeeDto getEmployeeById(Long id);

    // ✅ GET ALL
    List<EmployeeDto> getAllEmployees();

    // ✅ UPDATE
    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    // ✅ DELETE
    void deleteEmployee(Long id);
}
