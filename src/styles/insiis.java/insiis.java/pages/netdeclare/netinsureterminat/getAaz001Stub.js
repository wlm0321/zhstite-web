//ODA Generated JavaScript Stub for NetInsureTerminatVS.java.getAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz001Stub.js"></script>
function getAaz001(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netinsureterminat/GetAaz001Action.do?method=getAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

