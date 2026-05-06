//ODA Generated JavaScript Stub for NetVerifyVS.java.getComInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getComInfoStub.js"></script>
function getComInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetComInfoAction.do?method=getComInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

