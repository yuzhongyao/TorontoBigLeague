package com.example.demo.views.Admin;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.security.AuthenticationContext;
import jakarta.annotation.security.RolesAllowed;

@Route(value = "/admin/stats", layout = AdminLayout.class)
@RolesAllowed("ADMIN")
public class AdminStatTracker extends VerticalLayout {
    private final transient AuthenticationContext authenticationContext;

    public AdminStatTracker(AuthenticationContext authenticationContext){

        this.authenticationContext = authenticationContext;

        this.setAlignSelf(Alignment.CENTER);
        this.setAlignItems(Alignment.CENTER);

    }

}
