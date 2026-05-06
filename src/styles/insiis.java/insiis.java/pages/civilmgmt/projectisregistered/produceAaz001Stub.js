//ODA Generated JavaScript Stub for ProjectIsRegisteredVS.java.produceAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="produceAaz001Stub.js"></script>
function produceAaz001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/projectisregistered/ProduceAaz001Action.do?method=produceAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

