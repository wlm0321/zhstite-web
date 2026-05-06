//ODA Generated JavaScript Stub for ShbxtfqcVS.java.computeMedAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeMedAccountStub.js"></script>
function computeMedAccount(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/shbxtfqc/ComputeMedAccountAction.do?method=computeMedAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

