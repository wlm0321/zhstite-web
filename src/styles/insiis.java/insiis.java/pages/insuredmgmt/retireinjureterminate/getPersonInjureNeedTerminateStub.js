//ODA Generated JavaScript Stub for RetireInjureTerminateVS.java.getPersonInjureNeedTerminate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInjureNeedTerminateStub.js"></script>
function getPersonInjureNeedTerminate(sex,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sex = sex;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/retireinjureterminate/GetPersonInjureNeedTerminateAction.do?method=getPersonInjureNeedTerminate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

