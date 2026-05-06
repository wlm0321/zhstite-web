//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getTerminateEab001KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTerminateEab001KeyAndValueStub.js"></script>
function getTerminateEab001KeyAndValue(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetTerminateEab001KeyAndValueAction.do?method=getTerminateEab001KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

