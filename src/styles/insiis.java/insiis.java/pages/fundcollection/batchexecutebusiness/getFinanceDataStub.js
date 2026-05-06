//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.getFinanceData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceDataStub.js"></script>
function getFinanceData(aaz001,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/GetFinanceDataAction.do?method=getFinanceData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

