//ODA Generated JavaScript Stub for AlertRetireVS.java.checkYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkYearStub.js"></script>
function checkYear(aaz159,aac008,aae140,time,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.aac008 = aac008;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.time = time;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/CheckYearAction.do?method=checkYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

