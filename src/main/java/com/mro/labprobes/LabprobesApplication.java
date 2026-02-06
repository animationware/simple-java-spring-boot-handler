package com.mro.labprobes; // Main application package
import org.springframework.boot.SpringApplication; // It starts all application spring boot.
import org.springframework.boot.autoconfigure.SpringBootApplication; // It tells to spring boot , please start this app and initialize all the configurations automatically by detecting and scanning components

@SpringBootApplication //It specify that this class initialize the configuration, classes scanning and dependencies
public class LabprobesApplication { //Main application class

    public static void main(String[] args) { // It starts the main application function without return any value and making their access public.  It can receive parameters from console when is initialized.
        SpringApplication.run(LabprobesApplication.class, args); //It is like the power button of the application, it starts all the context, it configure and initialize all his components
    }
}

