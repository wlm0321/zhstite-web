//ODA Generated JavaScript Stub for MedMaternityVS.java.checkPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPeopleStub.js"></script>
function checkPeople(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medmaternity/CheckPeopleAction.do?method=checkPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

