//ODA Generated JavaScript Stub for NetVerifyVS.java.getPersonAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonAlterInfoStub.js"></script>
function getPersonAlterInfo(cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetPersonAlterInfoAction.do?method=getPersonAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

