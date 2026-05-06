//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.checkRetirePersonMedicalCollectTime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkRetirePersonMedicalCollectTimeStub.js"></script>
function checkRetirePersonMedicalCollectTime(aac001,time,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.time = time;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/CheckRetirePersonMedicalCollectTimeAction.do?method=checkRetirePersonMedicalCollectTime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

