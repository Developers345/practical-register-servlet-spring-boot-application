package com.bootmvc.servlet;

import com.bootmvc.entities.Bike;
import com.bootmvc.service.ManagedBikeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;


import java.io.IOException;
import java.util.List;


//@WebServlet(urlPatterns = { "/bikes" })
public class BikeServlet extends HttpServlet {


    //@Autowired
    private ManagedBikeService managedBikeService;

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<Bike> bikesList = managedBikeService.getBikes();
        req.setAttribute("bikes",bikesList);
        req.getRequestDispatcher("/WEB-INF/bikes.jsp")
                .forward(req, resp);
    }

    public void setManagedBikeService(ManagedBikeService managedBikeService) {
        this.managedBikeService = managedBikeService;
    }
}
