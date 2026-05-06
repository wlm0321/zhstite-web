//ODA Generated JavaScript Stub for InsureListPrintVS.java.getEaz076
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaz076Stub.js"></script>
function getEaz076(eab009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/insurelistprint/GetEaz076Action.do?method=getEaz076',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

