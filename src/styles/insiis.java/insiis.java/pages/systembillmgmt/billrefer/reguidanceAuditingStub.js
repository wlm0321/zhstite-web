//ODA Generated JavaScript Stub for BillReferVS.java.reguidanceAuditing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="reguidanceAuditingStub.js"></script>
function reguidanceAuditing(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/ReguidanceAuditingAction.do?method=reguidanceAuditing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

