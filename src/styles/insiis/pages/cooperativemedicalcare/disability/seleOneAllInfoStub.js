//ODA Generated JavaScript Stub for DisabilityRegisterVS.java.seleOneAllInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleOneAllInfoStub.js"></script>
function seleOneAllInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/SeleOneAllInfoAction.do?method=seleOneAllInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

