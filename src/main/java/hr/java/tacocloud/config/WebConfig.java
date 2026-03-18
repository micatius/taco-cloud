package hr.java.tacocloud.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//Most of the controllers you’ll write will follow that pattern. But when a controller is simple enough that it
//doesn’t populate a model or process input—as is the case with your HomeController—there’s another way that you
//can define the controller. Have a look at the next listing to see how you can declare a view controller—a controller
//that does nothing but forward the request to a view.
// Works on any Configuration class, including @SpringBootApplication which is also Config implicitly
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("home");
    }
}
