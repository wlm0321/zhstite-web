//ODA Generated JavaScript Stub for PaymentWageEnableVS.java.getOrgFundPayBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFundPayBaseStub.js"></script>
function getOrgFundPayBase(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/GetOrgFundPayBaseAction.do?method=getOrgFundPayBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

