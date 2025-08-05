package me.amiralles.virtualthreads.boundary;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.quarkus.panache.common.Sort;
import io.smallrye.common.annotation.RunOnVirtualThread;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import me.amiralles.virtualthreads.control.ApplicationService;
import me.amiralles.virtualthreads.entity.Application;
import org.jboss.logging.Logger;

import java.util.List;

@Path("/applications")
@ApplicationScoped
@Produces("application/json")
@Consumes("application/json")
@RunOnVirtualThread
public class ApplicationResource {
    private static final Logger LOGGER = Logger.getLogger(ApplicationResource.class.getName());

    @Inject
    ApplicationService applicationService;

    @GET
    public List<Application> getAllApplications() {
        LOGGER.info("Get all applications requested");
        return Application.listAll(Sort.by("name"));
    }

    @GET
    @Path("{id}")
    public Application getApplicationById(Long id) {
        LOGGER.info("Get application by id: " + id);
        return Application.findById(id);
    }

    @POST
    @Transactional
    public Response createApplication(Application application) {
        if (application == null || application.id != null) {
            LOGGER.error("Create application requested but id is null or already exists");
            throw new WebApplicationException("Application already exists.", 422);
        }
        LOGGER.info("Create application requested");
        return applicationService.createApplication(application);
    }

    @Provider
    public static class ErrorMapper implements ExceptionMapper<Exception> {

        @Inject
        ObjectMapper objectMapper;

        @Override
        public Response toResponse(Exception exception) {
            LOGGER.error("Failed to handle request", exception);

            int code = 500;
            if (exception instanceof WebApplicationException) {
                code = ((WebApplicationException) exception).getResponse().getStatus();
            }

            ObjectNode exceptionJson = objectMapper.createObjectNode();
            exceptionJson.put("exceptionType", ((Throwable) exception).getClass().getName());
            exceptionJson.put("code", code);

            if (exception.getMessage() != null) {
                exceptionJson.put("error", exception.getMessage());
            }

            return Response.status(code)
                    .entity(exceptionJson)
                    .build();
        }
    }
}
