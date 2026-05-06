//ODA Generated JavaScript Stub for QueryResultsVS.java.takeHkc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeHkc001Stub.js"></script>
function takeHkc001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/queryresults/TakeHkc001Action.do?method=takeHkc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

