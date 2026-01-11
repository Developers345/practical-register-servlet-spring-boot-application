package com.bootmvc;

import com.bootmvc.service.ManagedBikeService;
import com.bootmvc.servlet.BikeServlet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.Arrays;

@SpringBootApplication
@EnableJpaRepositories(basePackages = { "com.bootmvc.repositories" })
@EntityScan(basePackages = { "com.bootmvc.entities" })
//@ServletComponentScan(basePackages = { "com.bootmvc.servlet" })
public class BootWebServletApplication {

	@Bean
    public ServletRegistrationBean<BikeServlet> myServlet(ManagedBikeService managedBikeService)
	{
		 BikeServlet bikeServlet = new BikeServlet();
         ServletRegistrationBean<BikeServlet> servletRegistrationBean = new ServletRegistrationBean<>();
		bikeServlet.setManagedBikeService(managedBikeService);
		 servletRegistrationBean.setServlet(bikeServlet);
		servletRegistrationBean.addUrlMappings(new String[]{"/listBike"});
		servletRegistrationBean.setLoadOnStartup(1);

		return servletRegistrationBean;
	}

	public static void main(String[] args) {
		SpringApplication.run(BootWebServletApplication.class, args);

	}

}
