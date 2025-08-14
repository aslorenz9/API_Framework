Feature: Validar envío de XML cifrado con AES

  Scenario: Enviar XML cifrado exitosamente y obtener respuesta válida

    Given tengo los datos de entrada para generar el XML desde el archivo CSV
    When genero el XML y lo cifro con AES
    And envío el XML cifrado al servicio
    Then la respuesta descifrada debe ser válida y mostrarse en consola
