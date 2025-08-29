Feature:  Selección de fechas en el calendario

  Scenario: Selección de una fecha específica en un mes diferente

    Given que abro la página principal de JQuery Datepicker
    When hago clic en el la fecha
    And navega al próximo mes
    And selecciona el día 10 del próximo mes
    Then la fecha seleccionada es correcta
