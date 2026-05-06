//ODA Generated JavaScript Stub for ContrBaseAdjEventVS.java.getEaa023
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaa023Stub.js"></script>
function getEaa023(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/GetEaa023Action.do?method=getEaa023',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

