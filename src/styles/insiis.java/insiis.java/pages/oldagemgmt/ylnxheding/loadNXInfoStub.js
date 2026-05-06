//ODA Generated JavaScript Stub for YLnxchongxinhedingVS.java.loadNXInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadNXInfoStub.js"></script>
function loadNXInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ylnxheding/LoadNXInfoAction.do?method=loadNXInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

