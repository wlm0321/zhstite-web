//ODA Generated JavaScript Stub for BalanceAccountVS.java.fingByAaz
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="fingByAazStub.js"></script>
function fingByAaz(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/balanceaccount/FingByAazAction.do?method=fingByAaz',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

