//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.retrieveOwe
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveOweStub.js"></script>
function retrieveOwe(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/RetrieveOweAction.do?method=retrieveOwe',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

