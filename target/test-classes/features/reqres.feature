Feature: Pruebas de API en reqres.in

  Background:
    Given el servicio está disponible en "https://reqres.in/api"
    And el servicio responde correctamente

  @list
  Scenario: Listar usuarios y validar que la respuesta contenga al menos un usuario
    When solicita la lista de usuarios en la página 2
    Then la respuesta debe tener código 200
    And el cuerpo de la respuesta debe contener al menos un usuario

  @register
  Scenario: Registrar un nuevo usuario exitosamente
    Given se tienen los datos de un nuevo usuario
      | name  | job  |
      | Juan  | líder|
    When se envía la solicitud de registro
    Then la respuesta debe tener código 201
    And el cuerpo debe contener el id y createdAt del usuario creado

  @register-fail
  Scenario: Intentar registrar un usuario sin datos obligatorios (email vacío)
    Given se tienen datos incompletos para el registro
      | email |
      |       |
    When se envía la solicitud de registro a "/register"
    Then la respuesta debe tener código 400
    And el cuerpo debe contener un mensaje de error

  @update
  Scenario: Actualizar información de un usuario existente
    Given se tienen nuevos datos para el usuario con id 2
      | name       | job         |
      | Juan Pérez | desarrollador|
    When se envía la solicitud de actualización PUT
    Then la respuesta debe tener código 200
    And el cuerpo debe reflejar los datos actualizados y la fecha de actualización

  @delete
  Scenario: Eliminar un usuario existente
    Given se desea eliminar el usuario con id 2
    When se envía la solicitud de eliminación
    Then la respuesta debe tener código 204
    And el cuerpo de la respuesta debe estar vacío