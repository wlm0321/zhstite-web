//ODA Generated JavaScript Stub for PersonInsureChangeVS.java.checkUnitsInsureStatetwo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUnitsInsureStatetwoStub.js"></script>
function checkUnitsInsureStatetwo(aaz001,list1Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.list1Data = list1Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personinsurechange/CheckUnitsInsureStatetwoAction.do?method=checkUnitsInsureStatetwo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

