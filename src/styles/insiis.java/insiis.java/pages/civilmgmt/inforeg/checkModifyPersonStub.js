//ODA Generated JavaScript Stub for InfoRegVS.java.checkModifyPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkModifyPersonStub.js"></script>
function checkModifyPerson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/inforeg/CheckModifyPersonAction.do?method=checkModifyPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

