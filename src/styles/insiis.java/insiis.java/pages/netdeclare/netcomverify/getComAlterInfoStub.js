//ODA Generated JavaScript Stub for NetVerifyVS.java.getComAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getComAlterInfoStub.js"></script>
function getComAlterInfo(aab001,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetComAlterInfoAction.do?method=getComAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

