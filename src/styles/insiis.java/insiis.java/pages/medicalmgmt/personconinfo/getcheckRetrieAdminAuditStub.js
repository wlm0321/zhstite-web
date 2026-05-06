//ODA Generated JavaScript Stub for PersonconinfoVS.java.getcheckRetrieAdminAudit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getcheckRetrieAdminAuditStub.js"></script>
function getcheckRetrieAdminAudit(bsdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.bsdto = bsdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetcheckRetrieAdminAuditAction.do?method=getcheckRetrieAdminAudit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

