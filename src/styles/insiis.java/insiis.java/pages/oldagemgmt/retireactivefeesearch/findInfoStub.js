//ODA Generated JavaScript Stub for RetireactivefeeSearchVS.java.findInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfoStub.js"></script>
function findInfo(aaz001,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/retireactivefeesearch/FindInfoAction.do?method=findInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

