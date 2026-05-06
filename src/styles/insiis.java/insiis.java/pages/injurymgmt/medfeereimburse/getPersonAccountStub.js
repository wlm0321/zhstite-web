//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getPersonAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonAccountStub.js"></script>
function getPersonAccount(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetPersonAccountAction.do?method=getPersonAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

