package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.attendance.application.ports.in.student.CreateStudentUseCase;
import system.assistance.modules.attendance.application.ports.in.student.ListStudentUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.student.CreateStudentRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.StudentResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final CreateStudentUseCase createStudentUseCase;
    private final ListStudentUseCase listStudentUseCase;

    public StudentController(
        CreateStudentUseCase createStudentUseCase,
        ListStudentUseCase listStudentUseCase
    ) {
        this.createStudentUseCase = createStudentUseCase;
        this.listStudentUseCase = listStudentUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponse>> create(
        @Valid @RequestBody CreateStudentRequest request
    ) {

        StudentResponse response = createStudentUseCase.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                201,
                "Estudiante registrado exitosamente",
                response
            )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponse>>> findAll() {

        List<StudentResponse> response = listStudentUseCase.findAll();

        return ResponseEntity.ok(
            ApiResponse.ok(
                200,
                "Estudiantes obtenidos exitosamente",
                response
            )
        );
    }
}
