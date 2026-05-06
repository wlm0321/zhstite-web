//ODA Generated JavaScript Stub for ReturnPremiumVS.java.getDY
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDYStub.js"></script>
function getDY(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/returnpremium/GetDYAction.do?method=getDY',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

