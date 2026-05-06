//ODA Generated JavaScript Stub for TerminateRegVS.java.getPersonChangeState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonChangeStateStub.js"></script>
function getPersonChangeState(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetPersonChangeStateAction.do?method=getPersonChangeState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

