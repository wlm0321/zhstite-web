//ODA Generated JavaScript Stub for ContrBaseAdjEventVS.java.aab001Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="aab001InfoStub.js"></script>
function aab001Info(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/Aab001InfoAction.do?method=aab001Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

