//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.checkBeBoundPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBeBoundPeopleStub.js"></script>
function checkBeBoundPeople(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/CheckBeBoundPeopleAction.do?method=checkBeBoundPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

