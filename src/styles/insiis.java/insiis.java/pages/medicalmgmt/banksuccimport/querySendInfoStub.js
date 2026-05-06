//ODA Generated JavaScript Stub for BankSuccImportVS.java.querySendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySendInfoStub.js"></script>
function querySendInfo(begin,end,recaccountname,recaccount,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.recaccountname = recaccountname;
  ODA_TRANSMIT_OBJECT.recaccount = recaccount;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/banksuccimport/QuerySendInfoAction.do?method=querySendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

