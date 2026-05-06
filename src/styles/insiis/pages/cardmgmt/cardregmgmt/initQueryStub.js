//ODA Generated JavaScript Stub for CardRegMgmtVS.java.initQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="initQueryStub.js"></script>
function initQuery(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/cardregmgmt/InitQueryAction.do?method=initQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

