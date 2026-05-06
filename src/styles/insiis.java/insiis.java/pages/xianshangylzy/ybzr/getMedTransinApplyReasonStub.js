//ODA Generated JavaScript Stub for ylydzrShVS.java.getMedTransinApplyReason
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedTransinApplyReasonStub.js"></script>
function getMedTransinApplyReason(aac001,aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzr/GetMedTransinApplyReasonAction.do?method=getMedTransinApplyReason',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

