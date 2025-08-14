Feature: Pago Checkin API

  Scenario: WPP Liga Venta Normal Amex
    Given tengo los datos de entrada para generar el XML desde el archivo CSV "xml_001"
    When genero el XML y lo cifro con AES
    And envío el XML cifrado al servicio
    Then la respuesta descifrada debe ser válida y mostrarse en consola
    Then muestro la respuesta descifrada como XML
    And el status code de la respuesta debe ser 200
    And se deben registrar en el log el XML enviado y la respuesta descifrada
    And extraigo "P.url.reference" de la respuesta y guardo en "referencia"
