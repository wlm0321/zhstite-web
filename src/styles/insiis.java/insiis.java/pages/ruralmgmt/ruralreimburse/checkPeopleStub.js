//ODA Generated JavaScript Stub for ReiExpVS.java.checkPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPeopleStub.js"></script>
function checkPeople(mrriDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mrriDTO = mrriDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/CheckPeopleAction.do?method=checkPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

