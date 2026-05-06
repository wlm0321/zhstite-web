//ODA Generated JavaScript Stub for InsureAccountVS.java.checkac41Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkac41InfoStub.js"></script>
function checkac41Info(aac001,eac151,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac151 = eac151;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insureaccount/Checkac41InfoAction.do?method=checkac41Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

