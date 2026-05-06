//ODA Generated JavaScript Stub for DisposablePayment_jgVS.java.getAccountDTO
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAccountDTOStub.js"></script>
function getAccountDTO(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/disposablepayment_jg/GetAccountDTOAction.do?method=getAccountDTO',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

