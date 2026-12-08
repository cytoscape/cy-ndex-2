package org.cytoscape.cyndex2.internal.rest.endpoints;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.cytoscape.ci.model.CIResponse;
import org.cytoscape.cyndex2.internal.rest.response.AppInfoResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Apps: CyNDEx-2")
@Path("/cyndex2/v1")
public interface NdexBaseResource {

	@Schema(title = "App Info Response")
    public static class CIAppInfoResponse extends CIResponse<AppInfoResponse>{
    }
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/")
	@Operation(summary = "Provide basic information of the CyNDEx-2 app.", description = "App version and other basic information will be provided.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CIAppInfoResponse.class))) })
	public CIAppInfoResponse getAppInfo();
}
