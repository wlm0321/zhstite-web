//ODA Generated JavaScript Stub for LshChangeVS.java.getDb04Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDb04InfoStub.js"></script>
function getDb04Info(eab001,aae140,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/lshchange/GetDb04InfoAction.do?method=getDb04Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

