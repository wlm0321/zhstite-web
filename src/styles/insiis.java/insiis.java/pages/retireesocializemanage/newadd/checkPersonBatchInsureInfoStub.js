//ODA Generated JavaScript Stub for NewAddVS.java.checkPersonBatchInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
function checkPersonBatchInsureInfo(if01Data,eab009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.if01Data = if01Data;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/newadd/CheckPersonBatchInsureInfoAction.do?method=checkPersonBatchInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

