//ODA Generated JavaScript Stub for NetDeclareQueryVS.java.getNetDeclareVerifyAuditPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNetDeclareVerifyAuditPersonStub.js"></script>
function getNetDeclareVerifyAuditPerson(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclarequery/GetNetDeclareVerifyAuditPersonAction.do?method=getNetDeclareVerifyAuditPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

