//ODA Generated JavaScript Stub for KeyInfoAlterFirstAuditVS.java.firstauditsave
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="firstauditsaveStub.js"></script>
function firstauditsave(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/keyinfoalter/FirstauditsaveAction.do?method=firstauditsave',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

