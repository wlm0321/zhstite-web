//ODA Generated JavaScript Stub for PersonInsrueAlterVS.java.checkPersonIsRetireOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonIsRetireOrNotStub.js"></script>
function checkPersonIsRetireOrNot(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurealter/CheckPersonIsRetireOrNotAction.do?method=checkPersonIsRetireOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

