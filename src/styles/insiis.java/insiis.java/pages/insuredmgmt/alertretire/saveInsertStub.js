//ODA Generated JavaScript Stub for AddsInsertVS.java.saveInsert
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveInsertStub.js"></script>
function saveInsert(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretire/SaveInsertAction.do?method=saveInsert',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

