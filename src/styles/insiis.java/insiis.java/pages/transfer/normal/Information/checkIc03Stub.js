//ODA Generated JavaScript Stub for InformationTableUpVS.java.checkIc03
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIc03Stub.js"></script>
function checkIc03(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/CheckIc03Action.do?method=checkIc03',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

