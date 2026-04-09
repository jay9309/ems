package jayemployee.ems.backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import jayemployee.ems.backend.exception.ResourceNotFoundException;
import jayemployee.ems.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import jayemployee.ems.backend.Mapper.EmployeeMapper;
import jayemployee.ems.backend.dto.EmployeeDto;
import jayemployee.ems.backend.entity.Employee;
import jayemployee.ems.backend.service.EmployeeService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;

	// ✅ CREATE
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {

		Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		Employee savedEmployee = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}

	// ✅ GET BY ID
	@Override
	public EmployeeDto getEmployeeById(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

		return EmployeeMapper.mapToEmployeeDto(employee);
	}

	// ✅ GET ALL
	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();

		return employees.stream()
				.map(EmployeeMapper::mapToEmployeeDto)
				.collect(Collectors.toList());
	}

	// ✅ UPDATE
	@Override
	public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		employee.setFirstName(employeeDto.getFirstName());
		employee.setLastName(employeeDto.getLastName());
		employee.setEmail(employeeDto.getEmail());

		Employee updatedEmployee = employeeRepository.save(employee);

		return EmployeeMapper.mapToEmployeeDto(updatedEmployee);
	}

	// ✅ DELETE
	@Override
	public void deleteEmployee(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		employeeRepository.delete(employee);
	}
}