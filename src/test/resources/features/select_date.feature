Feature:  Selección de fecha en el calendario de JQueryUI

  Como usuario de la aplicación
  Quiero seleccionar una fecha en el


  Scenario: Selección del día 15 del mes actual

    Given que abro la página principal de JQuery Datepicker
    When hago clic en el la fecha
    And selecciono el día 15 del mes actual
    Then debería ver la fecha seleccionada en el campo de texto


