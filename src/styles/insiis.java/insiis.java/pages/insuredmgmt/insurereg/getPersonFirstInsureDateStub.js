//ODA Generated JavaScript Stub for InsureRegVS.java.getPersonFirstInsureDate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonFirstInsureDateStub.js"></script>
function getPersonFirstInsureDate(aac001,aac050,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac050 = aac050;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetPersonFirstInsureDateAction.do?method=getPersonFirstInsureDate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

