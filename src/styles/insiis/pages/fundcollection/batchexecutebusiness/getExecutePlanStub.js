//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.getExecutePlan
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getExecutePlanStub.js"></script>
function getExecutePlan(aaa121,aae002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/GetExecutePlanAction.do?method=getExecutePlan',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

