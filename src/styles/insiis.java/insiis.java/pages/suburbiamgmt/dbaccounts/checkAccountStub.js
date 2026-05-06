//ODA Generated JavaScript Stub for DbAccountsVS.java.checkAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAccountStub.js"></script>
function checkAccount(info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/dbaccounts/CheckAccountAction.do?method=checkAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

