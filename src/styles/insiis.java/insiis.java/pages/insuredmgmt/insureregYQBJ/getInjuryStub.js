//ODA Generated JavaScript Stub for InsureRegVS.java.getInjury
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInjuryStub.js"></script>
function getInjury(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetInjuryAction.do?method=getInjury',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

