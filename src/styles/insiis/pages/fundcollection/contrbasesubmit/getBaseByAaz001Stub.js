//ODA Generated JavaScript Stub for ContrBaseSubmitVS.java.getBaseByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBaseByAaz001Stub.js"></script>
function getBaseByAaz001(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbasesubmit/GetBaseByAaz001Action.do?method=getBaseByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

