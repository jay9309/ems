package jayemployee.ems.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jayemployee.ems.backend.dto.EmployeeDto;
import jayemployee.ems.backend.service.EmployeeService;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
@RestController
@CrossOrigin("*")
@RequestMapping ("/api/employees")
public class EmployeeController {
	private EmployeeService employeeService;
	@PostMapping
	public ResponseEntity<EmployeeDto>createEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
		EmployeeDto employee = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}
	// ✅ GET ALL
	@GetMapping
	public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
		List<EmployeeDto> employees = employeeService.getAllEmployees();
		return ResponseEntity.ok(employees);
	}
	// ✅ UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeDto> updateEmployee(
			@PathVariable Long id,
			@RequestBody EmployeeDto employeeDto) {

		EmployeeDto updatedEmployee = employeeService.updateEmployee(id, employeeDto);
		return ResponseEntity.ok(updatedEmployee);
	}
	// ✅ DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.ok("Employee deleted successfully");
	}
}
