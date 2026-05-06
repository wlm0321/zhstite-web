//ODA Generated JavaScript Stub for DoubleLowBackVS.java.getAb10Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAb10InfoStub.js"></script>
function getAb10Info(aac001,aae041,aae042,ezd001,aaz001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.ezd001 = ezd001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/doublelowback/GetAb10InfoAction.do?method=getAb10Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

