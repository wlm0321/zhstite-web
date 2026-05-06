//ODA Generated JavaScript Stub for NetNewAddRegverifyDDGSVS.java.saveToNet
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveToNetStub.js"></script>
function saveToNet(cae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae001 = cae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverifyDDGS/SaveToNetAction.do?method=saveToNet',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

