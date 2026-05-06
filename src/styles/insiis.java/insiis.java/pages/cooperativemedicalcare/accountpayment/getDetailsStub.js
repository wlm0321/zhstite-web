//ODA Generated JavaScript Stub for AccountPaymentVS.java.getDetails
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDetailsStub.js"></script>
function getDetails(ead001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/accountpayment/GetDetailsAction.do?method=getDetails',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

