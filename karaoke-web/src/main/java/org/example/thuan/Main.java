package org.example.thuan;

import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();

        tomcat.setPort(8080);

        tomcat.getConnector();

        File webapp = new File("karaoke-web/target/webapp");
        if (!webapp.exists()) {
            webapp = new File("target/webapp");
        }

        tomcat.addWebapp("", webapp.getAbsolutePath());

        tomcat.start();

        System.out.println("Server started");

        tomcat.getServer().await();
    }
}
