//ODA Generated JavaScript Stub for personPauseVS.java.getPersonInsurance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInsuranceStub.js"></script>
function getPersonInsurance(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/personpause/GetPersonInsuranceAction.do?method=getPersonInsurance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

