//ODA Generated JavaScript Stub for LowGuaranteePrintVS.java.updatePrintLog
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updatePrintLogStub.js"></script>
function updatePrintLog(hkc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/lowguaranteeprint/UpdatePrintLogAction.do?method=updatePrintLog',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

