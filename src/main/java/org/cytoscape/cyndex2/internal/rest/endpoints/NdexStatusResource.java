package org.cytoscape.cyndex2.internal.rest.endpoints;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.cytoscape.ci.model.CIResponse;
import org.cytoscape.cyndex2.internal.rest.parameter.AppStatusParameters;
import org.cytoscape.cyndex2.internal.rest.response.AppStatusResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Apps: CyNDEx-2")
@Path("/cyndex2/v1/status")
public interface NdexStatusResource {
	
	@Schema(title = "App Status Response")
    public static class CIAppStatusResponse extends CIResponse<AppStatusResponse<AppStatusParameters>>{
    }
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/")
	@Operation(summary = "Get current status of the CyNDEx app.", description = "Application status (choose or save) and other properties will be returned.", hidden = true, responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CIAppStatusResponse.class))) })
	public CIAppStatusResponse getAppStatus();
}
