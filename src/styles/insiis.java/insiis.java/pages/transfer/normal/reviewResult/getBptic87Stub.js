//ODA Generated JavaScript Stub for reviewResultVS.java.getBptic87
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBptic87Stub.js"></script>
function getBptic87(aaz341,aae408,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz341 = aaz341;
  ODA_TRANSMIT_OBJECT.aae408 = aae408;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/reviewResult/GetBptic87Action.do?method=getBptic87',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

