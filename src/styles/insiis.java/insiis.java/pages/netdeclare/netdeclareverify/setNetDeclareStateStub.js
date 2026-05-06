//ODA Generated JavaScript Stub for NetDeclareVS.java.setNetDeclareState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="setNetDeclareStateStub.js"></script>
function setNetDeclareState(cae001,cae006,cae009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae001 = cae001;
  ODA_TRANSMIT_OBJECT.cae006 = cae006;
  ODA_TRANSMIT_OBJECT.cae009 = cae009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/SetNetDeclareStateAction.do?method=setNetDeclareState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

