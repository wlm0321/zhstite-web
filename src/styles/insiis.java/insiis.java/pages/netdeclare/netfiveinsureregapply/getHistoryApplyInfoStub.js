//ODA Generated JavaScript Stub for NetFiveInsureregApplyVS.java.getHistoryApplyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHistoryApplyInfoStub.js"></script>
function getHistoryApplyInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netfiveinsureregapply/GetHistoryApplyInfoAction.do?method=getHistoryApplyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

