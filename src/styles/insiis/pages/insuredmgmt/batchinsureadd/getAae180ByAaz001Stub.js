//ODA Generated JavaScript Stub for BatchInsureAddVS.java.getAae180ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae180ByAaz001Stub.js"></script>
function getAae180ByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsureadd/GetAae180ByAaz001Action.do?method=getAae180ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

