//ODA Generated JavaScript Stub for BillReferVS.java.guidanceAuditing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="guidanceAuditingStub.js"></script>
function guidanceAuditing(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/GuidanceAuditingAction.do?method=guidanceAuditing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

