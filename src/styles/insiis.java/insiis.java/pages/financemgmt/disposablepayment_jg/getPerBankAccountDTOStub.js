//ODA Generated JavaScript Stub for DisposablePayment_jgVS.java.getPerBankAccountDTO
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPerBankAccountDTOStub.js"></script>
function getPerBankAccountDTO(aac001,aaa082,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaa082 = aaa082;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/disposablepayment_jg/GetPerBankAccountDTOAction.do?method=getPerBankAccountDTO',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

