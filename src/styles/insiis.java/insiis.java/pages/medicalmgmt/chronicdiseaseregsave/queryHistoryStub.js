//ODA Generated JavaScript Stub for ChronicDiseaseRegSaveVS.java.queryHistory
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryHistoryStub.js"></script>
function queryHistory(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/chronicdiseaseregsave/QueryHistoryAction.do?method=queryHistory',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

