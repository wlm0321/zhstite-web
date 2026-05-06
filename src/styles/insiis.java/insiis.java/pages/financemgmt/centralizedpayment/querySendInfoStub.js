//ODA Generated JavaScript Stub for CentralizedPaymentVS.java.querySendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySendInfoStub.js"></script>
function querySendInfo(balanceproject,begin,end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.balanceproject = balanceproject;
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/centralizedpayment/QuerySendInfoAction.do?method=querySendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

