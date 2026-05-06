//ODA Generated JavaScript Stub for BankBackVS.java.loadPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPayInfoStub.js"></script>
function loadPayInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/bankback/LoadPayInfoAction.do?method=loadPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

