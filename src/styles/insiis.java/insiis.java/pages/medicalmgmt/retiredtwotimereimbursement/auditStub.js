//ODA Generated JavaScript Stub for RetiredTwoTimeReimbursementVS.java.audit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="auditStub.js"></script>
function audit(aaz002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/retiredtwotimereimbursement/AuditAction.do?method=audit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

