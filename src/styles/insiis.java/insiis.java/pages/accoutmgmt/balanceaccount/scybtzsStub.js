//ODA Generated JavaScript Stub for BalanceAccountVS.java.scybtzs
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="scybtzsStub.js"></script>
function scybtzs(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/balanceaccount/ScybtzsAction.do?method=scybtzs',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

