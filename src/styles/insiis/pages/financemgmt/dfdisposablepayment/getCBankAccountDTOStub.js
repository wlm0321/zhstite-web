//ODA Generated JavaScript Stub for DfDisposablePaymentVS.java.getCBankAccountDTO
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCBankAccountDTOStub.js"></script>
function getCBankAccountDTO(aac001,aaa082,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaa082 = aaa082;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/dfdisposablepayment/GetCBankAccountDTOAction.do?method=getCBankAccountDTO',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

