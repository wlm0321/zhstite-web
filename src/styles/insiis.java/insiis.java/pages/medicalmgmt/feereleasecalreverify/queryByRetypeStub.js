//ODA Generated JavaScript Stub for FeereleasecalReverifyVS.java.queryByRetype
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByRetypeStub.js"></script>
function queryByRetype(eke054,aae016,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/feereleasecal/QueryByRetypeAction.do?method=queryByRetype',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

