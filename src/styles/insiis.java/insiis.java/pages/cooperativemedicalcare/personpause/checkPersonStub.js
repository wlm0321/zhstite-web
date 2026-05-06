//ODA Generated JavaScript Stub for personPauseVS.java.checkPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStub.js"></script>
function checkPerson(aac001,eac177,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac177 = eac177;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/personpause/CheckPersonAction.do?method=checkPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

