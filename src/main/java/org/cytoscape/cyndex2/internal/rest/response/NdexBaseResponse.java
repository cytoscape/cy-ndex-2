package org.cytoscape.cyndex2.internal.rest.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response for import API call.")
public final class NdexBaseResponse {

	@Schema(description = "Cytoscape session-unique ID (SUID) of the new network imported from NDEx")
	public Long suid;
	
	@Schema(description = "NDEx network UUID")
	public String uuid;

	public NdexBaseResponse(final Long suid, final String uuid) {
		this.suid = suid;
		this.uuid = uuid;
	}
}
