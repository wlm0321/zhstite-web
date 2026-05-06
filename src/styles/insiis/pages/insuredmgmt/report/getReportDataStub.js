//ODA Generated JavaScript Stub for PrintAgainVS.java.getReportData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getReportDataStub.js"></script>
function getReportData(icn200,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.icn200 = icn200;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/report/GetReportDataAction.do?method=getReportData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

