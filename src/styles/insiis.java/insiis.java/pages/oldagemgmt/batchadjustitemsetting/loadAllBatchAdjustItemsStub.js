//ODA Generated JavaScript Stub for BatchAdjustItemSettingVS.java.loadAllBatchAdjustItems
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAllBatchAdjustItemsStub.js"></script>
function loadAllBatchAdjustItems(eae003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/batchadjustitemsetting/LoadAllBatchAdjustItemsAction.do?method=loadAllBatchAdjustItems',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

