//ODA Generated JavaScript Stub for BankFailImportVS.java.queryFailInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFailInfoStub.js"></script>
function queryFailInfo(begin,end,beginfs,endfs,recaccountname,recaccount,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.beginfs = beginfs;
  ODA_TRANSMIT_OBJECT.endfs = endfs;
  ODA_TRANSMIT_OBJECT.recaccountname = recaccountname;
  ODA_TRANSMIT_OBJECT.recaccount = recaccount;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankfailimport/QueryFailInfoAction.do?method=queryFailInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

