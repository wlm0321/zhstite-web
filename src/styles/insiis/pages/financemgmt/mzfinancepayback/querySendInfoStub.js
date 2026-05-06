//ODA Generated JavaScript Stub for MzFinancePayBackVS.java.querySendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySendInfoStub.js"></script>
function querySendInfo(vouno,begin,end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.vouno = vouno;
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/mzfinancepayback/QuerySendInfoAction.do?method=querySendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

