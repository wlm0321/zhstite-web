//ODA Generated JavaScript Stub for RetiredFeeReleaseCalVS.java.queryByRetire
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByRetireStub.js"></script>
function queryByRetire(medDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.medDTO = medDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/feereleasecal/QueryByRetireAction.do?method=queryByRetire',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

