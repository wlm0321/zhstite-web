//ODA Generated JavaScript Stub for BalanceAccountVS.java.sczbs
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sczbsStub.js"></script>
function sczbs(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/balanceaccount/SczbsAction.do?method=sczbs',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

