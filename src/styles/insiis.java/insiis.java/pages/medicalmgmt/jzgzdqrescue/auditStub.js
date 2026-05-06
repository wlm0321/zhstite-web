//ODA Generated JavaScript Stub for JzgzdqRescueVS.java.audit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="auditStub.js"></script>
function audit(jzdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.jzdto = jzdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/jzgzdqrescue/AuditAction.do?method=audit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

