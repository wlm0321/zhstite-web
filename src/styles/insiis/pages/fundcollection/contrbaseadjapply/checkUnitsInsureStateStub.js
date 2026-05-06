//ODA Generated JavaScript Stub for ContrBaseAdjBathApplVS.java.checkUnitsInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUnitsInsureStateStub.js"></script>
function checkUnitsInsureState(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/CheckUnitsInsureStateAction.do?method=checkUnitsInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

