//ODA Generated JavaScript Stub for TerminateRegVS.java.checkOrgFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrgFundStub.js"></script>
function checkOrgFund(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/terminatereg/CheckOrgFundAction.do?method=checkOrgFund',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

