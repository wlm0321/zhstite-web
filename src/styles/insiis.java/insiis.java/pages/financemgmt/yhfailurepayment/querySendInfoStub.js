//ODA Generated JavaScript Stub for YhfailurePaymentVS.java.querySendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySendInfoStub.js"></script>
function querySendInfo(balanceproject,begin,end,aac003,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.balanceproject = balanceproject;
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/yhfailurepayment/QuerySendInfoAction.do?method=querySendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

