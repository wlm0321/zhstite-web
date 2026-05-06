//ODA Generated JavaScript Stub for NewAddVS.java.checkPersonBatchInsureInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureInfo2Stub.js"></script>
function checkPersonBatchInsureInfo2(if02Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.if02Data = if02Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/newadd/CheckPersonBatchInsureInfo2Action.do?method=checkPersonBatchInsureInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

