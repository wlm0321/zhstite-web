//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.getBankAccountInfo1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankAccountInfo1Stub.js"></script>
function getBankAccountInfo1(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/GetBankAccountInfo1Action.do?method=getBankAccountInfo1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

