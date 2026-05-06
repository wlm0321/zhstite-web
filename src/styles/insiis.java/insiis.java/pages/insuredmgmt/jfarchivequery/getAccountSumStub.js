//ODA Generated JavaScript Stub for JFArchiveQueryVS.java.getAccountSum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAccountSumStub.js"></script>
function getAccountSum(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jfarchivequery/GetAccountSumAction.do?method=getAccountSum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

