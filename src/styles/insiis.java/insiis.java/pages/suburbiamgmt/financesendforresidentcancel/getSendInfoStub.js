//ODA Generated JavaScript Stub for FinanceSendForResidentInsurVS.java.getSendInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSendInfoStub.js"></script>
function getSendInfo(begin,end,EAB009,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.EAB009 = EAB009;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/financesendforresidentinsur/GetSendInfoAction.do?method=getSendInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

