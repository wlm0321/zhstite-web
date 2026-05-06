//ODA Generated JavaScript Stub for personQueryInfoVS.java.saveybLn
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveybLnStub.js"></script>
function saveybLn(aac001,path,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.path = path;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personquery/SaveybLnAction.do?method=saveybLn',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

