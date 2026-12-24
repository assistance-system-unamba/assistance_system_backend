package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.attendance.application.ports.in.person.CreatePersonUseCase;
import system.assistance.modules.attendance.application.ports.in.person.ListPersonUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.person.CreatePersonRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final CreatePersonUseCase createPersonUseCase;
    private final ListPersonUseCase listPersonsUseCase;


    public PersonController(
        CreatePersonUseCase createPersonUseCase,
        ListPersonUseCase listPersonsUseCase
    ) {
        this.createPersonUseCase = createPersonUseCase;
        this.listPersonsUseCase = listPersonsUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PersonResponse>> createPerson(
        @Valid @RequestBody CreatePersonRequest request
    ){
        PersonResponse response = createPersonUseCase.execute(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.ok(
                        HttpStatus.CREATED.value(),
                        "Person registrada correctamente",
                        response
                )
        );
    }

    @PostMapping("/assignCard")
    public ResponseEntity<ApiResponse<PersonResponse>> assignCard(

    ){

        return null;
    }

    @GetMapping("/people")
    public ResponseEntity<ApiResponse<List<PersonResponse>>> list(){
        List<PersonResponse> response = listPersonsUseCase.execute();

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Personas obtenidas correctamente",
                        response
                )
        );
    }
}
