//ODA Generated JavaScript Stub for AlertRetireVS.java.checkac43
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkac43Stub.js"></script>
function checkac43(aac001,begintime,endtime,aae140,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.begintime = begintime;
  ODA_TRANSMIT_OBJECT.endtime = endtime;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/Checkac43Action.do?method=checkac43',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

