//ODA Generated JavaScript Stub for NetContinueAddAutoDDGSVS.java.checkBarMSG
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBarMSGStub.js"></script>
function checkBarMSG(data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.data = data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netcontinueaddverifyDDGS/CheckBarMSGAction.do?method=checkBarMSG',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

