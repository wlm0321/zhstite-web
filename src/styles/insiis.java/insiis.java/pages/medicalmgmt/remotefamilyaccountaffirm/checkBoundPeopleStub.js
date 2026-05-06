//ODA Generated JavaScript Stub for RemoteFamilyAccountAffirmVS.java.checkBoundPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBoundPeopleStub.js"></script>
function checkBoundPeople(aae135,aac003,aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/remotefamilyaccountaffirm/CheckBoundPeopleAction.do?method=checkBoundPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

