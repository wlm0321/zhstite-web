//ODA Generated JavaScript Stub for OldPrintVS.java.findOldageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOldageInfoStub.js"></script>
function findOldageInfo(eae003,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/oldprint/FindOldageInfoAction.do?method=findOldageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

