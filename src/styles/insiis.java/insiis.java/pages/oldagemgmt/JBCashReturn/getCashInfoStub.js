//ODA Generated JavaScript Stub for JBCashReturnVS.java.getCashInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCashInfoStub.js"></script>
function getCashInfo(aac001,aae041,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/JBCashReturn/GetCashInfoAction.do?method=getCashInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

