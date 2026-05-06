//ODA Generated JavaScript Stub for AccountPaymentVS.java.getTaxAccountData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTaxAccountDataStub.js"></script>
function getTaxAccountData(aaz001,aac001,aae140,begin_time,end_time,ead136,aab033,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.begin_time = begin_time;
  ODA_TRANSMIT_OBJECT.end_time = end_time;
  ODA_TRANSMIT_OBJECT.ead136 = ead136;
  ODA_TRANSMIT_OBJECT.aab033 = aab033;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/accountpayment/GetTaxAccountDataAction.do?method=getTaxAccountData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

