//ODA Generated JavaScript Stub for SendFinanceVS.java.getSendNum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSendNumStub.js"></script>
function getSendNum(procdate,aab301,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.procdate = procdate;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/sendfinance/GetSendNumAction.do?method=getSendNum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

