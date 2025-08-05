package me.amiralles.virtualthreads.control;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import me.amiralles.virtualthreads.boundary.ApplicationResource;
import me.amiralles.virtualthreads.entity.Application;
import me.amiralles.virtualthreads.entity.ApplicationStatus;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ApplicationService {
    private static final Logger LOGGER = Logger.getLogger(ApplicationService.class.getName());

    public Response createApplication(Application application) {
        application.status = ApplicationStatus.STARTED;
        application.persist();
        LOGGER.info("Application persisted");
        return Response.ok(application).build();
    }
}
