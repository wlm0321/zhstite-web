//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.takePerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takePersonStub.js"></script>
function takePerson(filter,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.filter = filter;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/TakePersonAction.do?method=takePerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

