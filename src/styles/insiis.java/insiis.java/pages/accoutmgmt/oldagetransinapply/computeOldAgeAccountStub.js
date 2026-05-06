//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.computeOldAgeAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeOldAgeAccountStub.js"></script>
function computeOldAgeAccount(accountData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.accountData = accountData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/ComputeOldAgeAccountAction.do?method=computeOldAgeAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

