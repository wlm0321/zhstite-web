//ODA Generated JavaScript Stub for AccountldVS.java.checkPeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPeopleStub.js"></script>
function checkPeople(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/accountld/CheckPeopleAction.do?method=checkPeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

