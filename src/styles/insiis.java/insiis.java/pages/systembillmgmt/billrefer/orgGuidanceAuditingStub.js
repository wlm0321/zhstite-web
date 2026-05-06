//ODA Generated JavaScript Stub for BillReferVS.java.orgGuidanceAuditing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="orgGuidanceAuditingStub.js"></script>
function orgGuidanceAuditing(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/OrgGuidanceAuditingAction.do?method=orgGuidanceAuditing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

