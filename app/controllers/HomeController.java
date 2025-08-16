package controllers;

import java.io.File;
import play.mvc.*;

public class HomeController extends Controller {

    public Result index() {
        File file = new File("public/index.html");
        return ok().sendFile(file, true);
    }

}
