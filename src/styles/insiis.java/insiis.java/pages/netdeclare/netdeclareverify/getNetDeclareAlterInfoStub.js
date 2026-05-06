//ODA Generated JavaScript Stub for NetDeclareVS.java.getNetDeclareAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNetDeclareAlterInfoStub.js"></script>
function getNetDeclareAlterInfo(cae001,cae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae001 = cae001;
  ODA_TRANSMIT_OBJECT.cae002 = cae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetNetDeclareAlterInfoAction.do?method=getNetDeclareAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

