package org.cytoscape.cyndex2.internal.rest.response;

import java.util.Collection;

import org.cytoscape.cyndex2.internal.rest.SimpleNetworkSummary;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Summary of a network collection.")
public class SummaryResponse {
	
	
	@Schema(description = "SUID of the current network")
	public Long currentNetworkSuid;
	
	@Schema(description = "Summary of the collection (= root network)")
	public SimpleNetworkSummary currentRootNetwork;
	
	@Schema(description = "Summary of all networks in the collection")
	public Collection<SimpleNetworkSummary> members;
}
