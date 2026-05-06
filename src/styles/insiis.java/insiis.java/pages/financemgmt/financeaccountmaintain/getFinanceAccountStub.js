//ODA Generated JavaScript Stub for FinanceAccountMaintainVS.java.getFinanceAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceAccountStub.js"></script>
function getFinanceAccount(ead005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeaccountmaintain/GetFinanceAccountAction.do?method=getFinanceAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

