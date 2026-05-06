//ODA Generated JavaScript Stub for SendBankSbVS.java.querySendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySendInfoStub.js"></script>
function querySendInfo(begin,end,aaz030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.aaz030 = aaz030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/sendbanksb/QuerySendInfoAction.do?method=querySendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

