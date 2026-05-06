//ODA Generated JavaScript Stub for ContrBaseAdjEventVS.java.getAab019
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab019Stub.js"></script>
function getAab019(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/GetAab019Action.do?method=getAab019',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

