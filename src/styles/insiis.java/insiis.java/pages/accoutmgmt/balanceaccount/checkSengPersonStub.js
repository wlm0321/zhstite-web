//ODA Generated JavaScript Stub for BalanceAccountVS.java.checkSengPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkSengPersonStub.js"></script>
function checkSengPerson(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/balanceaccount/CheckSengPersonAction.do?method=checkSengPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

