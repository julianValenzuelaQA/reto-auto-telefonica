package com.telefonica.jquery.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class HomePage extends PageObject {

    public static final String URL = "https://jqueryui.com/datepicker/";


    public static final Target DATA_PICKER = Target.the("Data picker")
            .locatedBy(".hasDatepicker");

    public static final Target DAY = Target.the("día 15 del calendari")
            .locatedBy("//a[@data-date='15']");

    public static final Target DAY_10 = Target.the("día 10 del calendari")
            .locatedBy("//a[@data-date='10']");

    public static final Target DATA_TIME = Target.the("Campo fecha")
            .locatedBy("#datepicke");

    public static final Target BUTTON_NEXT_MOUNT = Target.the("Flecha mes siguiente")
            .locatedBy("//a[@class='ui-datepicker-next ui-corner-all']");


}
