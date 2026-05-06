//ODA Generated JavaScript Stub for PaymentWageQueryVS.java.getOrgPaymentWageParaInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgPaymentWageParaInfoStub.js"></script>
function getOrgPaymentWageParaInfo(aaz001,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwagequery/GetOrgPaymentWageParaInfoAction.do?method=getOrgPaymentWageParaInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

