//ODA Generated JavaScript Stub for PrintAgainVS.java.getPrintItemByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPrintItemByAac001Stub.js"></script>
function getPrintItemByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/report/GetPrintItemByAac001Action.do?method=getPrintItemByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

