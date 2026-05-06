//ODA Generated JavaScript Stub for PrematchDirectoryAuditVS.java.saveToAll
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveToAllStub.js"></script>
function saveToAll(cdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cdto = cdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/prematchdirectoryaudit/SaveToAllAction.do?method=saveToAll',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

