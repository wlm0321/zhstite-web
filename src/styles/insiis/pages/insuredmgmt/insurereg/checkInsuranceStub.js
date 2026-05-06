//ODA Generated JavaScript Stub for InsureRegVS.java.checkInsurance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInsuranceStub.js"></script>
function checkInsurance(aaz001,aac001,ac01Data,eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/CheckInsuranceAction.do?method=checkInsurance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

