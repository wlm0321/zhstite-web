//ODA Generated JavaScript Stub for BatchTerminateVS.java.checkOrgInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrgInsureStateStub.js"></script>
function checkOrgInsureState(eab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchterminate/CheckOrgInsureStateAction.do?method=checkOrgInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

