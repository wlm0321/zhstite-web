//ODA Generated JavaScript Stub for MedTransoutApplyVS.java.computeMedAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeMedAccountStub.js"></script>
function computeMedAccount(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medtransoutapply/ComputeMedAccountAction.do?method=computeMedAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

