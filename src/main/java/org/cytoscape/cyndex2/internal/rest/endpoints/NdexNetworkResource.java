package org.cytoscape.cyndex2.internal.rest.endpoints;

import java.io.InputStream;
import java.util.Map;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.cytoscape.ci.model.CIResponse;
import org.cytoscape.cyndex2.internal.rest.parameter.NDExBasicSaveParameters;
import org.cytoscape.cyndex2.internal.rest.parameter.NDExImportParameters;
import org.cytoscape.cyndex2.internal.rest.parameter.NDExSaveParameters;
import org.cytoscape.cyndex2.internal.rest.response.NdexBaseResponse;
import org.cytoscape.cyndex2.internal.rest.response.SummaryResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Apps: CyNDEx-2")
@Path("/cyndex2/v1/networks")
public interface NdexNetworkResource {
	
	
	@Schema(title = "Summary Response")
    public static class CISummaryResponse extends CIResponse<SummaryResponse>{/**/
    }

	@Operation(summary = "Get the summary of current network and collection.", description = "Returns summary of collection contains current network.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CISummaryResponse.class))) })
	@GET
	@Path("/current")
	@Produces(MediaType.APPLICATION_JSON)
	public CISummaryResponse getCurrentNetworkSummary();
	
	@Operation(summary = "Get the summary of specified network and collection.", description = "Returns summary of collection containing the specified network.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CISummaryResponse.class))) })
	@GET
	@Path("/{suid}")
	@Produces(MediaType.APPLICATION_JSON)
	public CISummaryResponse getNetworkSummary(
			@Parameter(description = "Cytoscape Collection/Subnetwork SUID") @PathParam("suid")final Long suid);


	@Schema(title = "NDEx Base Response")
    public static class CINdexBaseResponse extends CIResponse<NdexBaseResponse>{/**/}
	
	@POST
	@Produces("application/json")
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("/")
	@Operation(summary = "Import network from NDEx", description = "Import network(s) from NDEx.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
						@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class)))
					})
	public CINdexBaseResponse createNetworkFromNdex(
			 @RequestBody(description = "Raw CX object to be imported to Cytoscape.", required = true) NDExImportParameters params);
	

	@POST
	@Produces("application/json")
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("/cx")
	@Operation(summary = "Import network(s) from cyRestClient", description = "Import network(s) from cyRestClient.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
/*	@ApiResponses(value = {
						@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class)))
					}) */
	public CINdexBaseResponse createNetworkFromCx(
			@RequestBody(description = "CX network", required = true,
					content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = "array", description = "CX network (an array of CX aspects)"))) final InputStream is
			/* @Context HttpServletRequest request /*, byte[] input*//*NdexImportParams params*/);

	
	@POST
	@Produces("application/json")
	@Consumes("application/json")
	@Path("/current")
	@Operation(summary = "Save current network/collection to NDEx", description = "Save current network/collection to NDEx", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
			@ApiResponse(responseCode = "404", description = "Current network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))), })
	public CINdexBaseResponse saveCurrentNetworkToNdex(
			@RequestBody(description = "Properties required to save current network to NDEx.", required = true) final NDExSaveParameters params);
	
	@POST
	@Produces("application/json")
	@Consumes("application/json")
	@Path("/{suid}")
	@Operation(summary = "Save network/collection to NDEx", description = "Save a network/collection to NDEx", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
			@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))), })
	public CINdexBaseResponse saveNetworkToNdex(
			@Parameter(description = "Cytoscape Collection/Subnetwork SUID") @PathParam("suid") Long suid,
			@RequestBody(description = "Properties required to save network to NDEx.", required = true) final NDExSaveParameters params);

	
	@PUT
	@Produces("application/json")
	@Consumes("application/json")
	@Path("/{suid}")
	@Operation(summary = "Update an existing NDEx network entry", description = "Update an NDEx network.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
			@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))), })
	public CINdexBaseResponse updateNetworkInNdex(
			@Parameter(description = "Cytoscape Collection/Subnetwork SUID") @PathParam("suid") Long suid,
			@RequestBody(description = "Properties required to update a network record in NDEx.", required = true) final NDExBasicSaveParameters params);

	
	@PUT
	@Produces("application/json")
	@Consumes("application/json")
	@Path("/{suid}/NDEXUUID")
	@Operation(summary = "Set the associcated NDEx UUID in the specified network", description = "Set NDEx UUID in a network.", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
			@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))), })
	public CINdexBaseResponse updateNdexUUIDOfNetwork(
			@Parameter(description = "Cytoscape Collection/Subnetwork SUID") @PathParam("suid") Long suid,
			@RequestBody(description = "Properties required to update a network record in NDEx.", required = true) final Map<String,String> rec);
	
	
	@PUT
	@Produces("application/json")
	@Consumes("application/json")
	@Path("/current")
	@Operation(summary = "Update current Cytoscape network record in NDEx", description = "Update current network's record in NDEx", responses = { @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))) })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "404", description = "Network does not exist", content = @Content(schema = @Schema(implementation = CINdexBaseResponse.class))), })
	public CINdexBaseResponse updateCurrentNetworkInNdex(
			@RequestBody(description = "Properties required to update a network record in NDEx.", required = true) final NDExBasicSaveParameters params);
}
