//ODA Generated JavaScript Stub for NetInsureTerminatDDGSVS.java.getError
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getErrorStub.js"></script>
function getError(data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.data = data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netinsureterminatDDGS/GetErrorAction.do?method=getError',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

