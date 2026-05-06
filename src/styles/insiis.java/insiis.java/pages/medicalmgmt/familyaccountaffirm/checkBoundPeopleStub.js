//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.checkBoundPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBoundPeopleStub.js"></script>
function checkBoundPeople(aac001,aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/CheckBoundPeopleAction.do?method=checkBoundPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

