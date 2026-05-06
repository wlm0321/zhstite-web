//ODA Generated JavaScript Stub for MergeEmployeeVS.java.updateInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateInsureStub.js"></script>
function updateInsure(grid2Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid2Data = grid2Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/mergeemployee/UpdateInsureAction.do?method=updateInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

