//ODA Generated JavaScript Stub for DeadpeoplemgmtVS.java.Query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="QueryStub.js"></script>
function Query(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/deadpeoplemgmt/QueryAction.do?method=Query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

