//ODA Generated JavaScript Stub for InformationTableUpVS.java.calculatertOldAgeAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculatertOldAgeAccountStub.js"></script>
function calculatertOldAgeAccount(aac001,eac038,eac040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac038 = eac038;
  ODA_TRANSMIT_OBJECT.eac040 = eac040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/CalculatertOldAgeAccountAction.do?method=calculatertOldAgeAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

