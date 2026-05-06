//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.checkRetirePersonAge
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkRetirePersonAgeStub.js"></script>
function checkRetirePersonAge(aac001,eab001,aae035,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  ODA_TRANSMIT_OBJECT.aae035 = aae035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/CheckRetirePersonAgeAction.do?method=checkRetirePersonAge',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

