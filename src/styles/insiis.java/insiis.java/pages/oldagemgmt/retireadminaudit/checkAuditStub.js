//ODA Generated JavaScript Stub for RetireAdminAuditVS.java.checkAudit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAuditStub.js"></script>
function checkAudit(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/retireadminaudit/CheckAuditAction.do?method=checkAudit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

