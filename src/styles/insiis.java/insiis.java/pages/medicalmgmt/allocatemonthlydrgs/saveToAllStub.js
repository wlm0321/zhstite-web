//ODA Generated JavaScript Stub for AllocateMonthlyDrgsVS.java.saveToAll
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveToAllStub.js"></script>
function saveToAll(grid1Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid1Data = grid1Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allocatemonthlydrgs/SaveToAllAction.do?method=saveToAll',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

