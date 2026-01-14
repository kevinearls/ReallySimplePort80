package dev.kearls.reallysimpleport80;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.net.InetAddress;
import java.net.UnknownHostException;

@Controller
public class MainController {
    private final Logger logger = LoggerFactory.getLogger(MainController.class);

    @GetMapping("/")
    public String index(final Model model) {
        InetAddress ip = null;
        try {
            ip = InetAddress.getLocalHost();
            logger.info("IP: " + ip.getHostAddress());
            model.addAttribute("ip", ip.getHostAddress());
        } catch (UnknownHostException e) {
            logger.error("Unable to get local host IP", e);
        }

        return "index";
    }
}
